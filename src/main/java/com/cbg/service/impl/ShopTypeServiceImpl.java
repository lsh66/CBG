package com.cbg.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cbg.dto.Result;
import com.cbg.entity.ShopType;
import com.cbg.mapper.ShopTypeMapper;
import com.cbg.service.IShopTypeService;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

import static com.cbg.utils.SystemConstants.CACHE_SHOP_KEY;
import static com.cbg.utils.SystemConstants.CACHE_SHOP_TYPE_KEY;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author 虎哥
 * @since 2021-12-22
 */
@Service
public class ShopTypeServiceImpl extends ServiceImpl<ShopTypeMapper, ShopType> implements IShopTypeService {

    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Override
    public Result queryTypeList() {
        //1.从redis查询商铺缓存
        List<String> shopTypeJson = stringRedisTemplate.opsForList().range(CACHE_SHOP_KEY, 0, -1);
        //2.判断是否存在
        if(CollectionUtil.isNotEmpty(shopTypeJson))
        {
            //3.Json字符串转对象，排序返回
            List<ShopType> shopType = shopTypeJson.stream().map(json -> JSONUtil.toBean(json, ShopType.class)).sorted().toList();
            return Result.ok(shopType);



        }
        //4.不存在，根据id查询数据库
        List<ShopType> shopTypes = query().orderByAsc("sort").list();
        //5.数据库不存在，返回错误
        if(CollectionUtil.isEmpty(shopTypes))
        {

            return Result.fail("商铺类型不存在");
        }
        //6. 存在， 写入Redis，这里使用Redis的List类型，String类型，就是直接所有都写在一起，对内存开销比较大。
        //            // 要将List中的每个元素(元素类型ShopType) ，每个元素都要单独转成JSON，使用stream流的map映射
        //            // Hutools里的 BeanUtil.copyToList 本来想模仿UserService中的写法，
        //            // 传入一个CopyOptions的，但是setFieldValueEditor貌似只对beanToMap有效
        //            // 改用流的形式转换每个list元素
                List<String> shopTypesJson = shopTypes.stream()
                        .map(shopType -> JSONUtil.toJsonStr(shopTypes))
                        .collect(Collectors.toList());
                // 因为从数据库读出来的时候已经是按照顺序读出来的，这里想要维持顺序必须从右边push，类似队列
        Long l = stringRedisTemplate.opsForList().rightPushAll(CACHE_SHOP_TYPE_KEY, shopTypesJson);


        //7.返回
        return Result.ok(shopTypes);
    }
}
