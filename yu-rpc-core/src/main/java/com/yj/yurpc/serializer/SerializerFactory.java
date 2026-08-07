package com.yj.yurpc.serializer;


import com.yj.yurpc.spi.SpiLoader;

import java.util.HashMap;
import java.util.Map;

/**
 * 序列化器工厂（用于获取序列化器对象）
 */
public class SerializerFactory {

//    /**
//     * 序列化映射（用于实现单列）
//     */
//    private static  Map<String, Serializer> KEY_SERIALIZER_MAP = new HashMap<String,Serializer>
//            (){{
//                put(SerializerKeys.JDK,new JdkSerializer());
//                put(SerializerKeys.JSON,new JsonSerializer());
//                put(SerializerKeys.KRYO,new KryoSerializer());
//                put(SerializerKeys.HESSIAN,new HessianSerializer());
//    }};
//
//    /**
//     * 默认序列化器
//     */
//    private static final Serializer DEFAULT_SERIALIZER = KEY_SERIALIZER_MAP.get(SerializerKeys.JDK);
//
//    /**
//     * 获取实例
//     */
//    public static Serializer getInstance(String key){
//        return KEY_SERIALIZER_MAP.getOrDefault(key,DEFAULT_SERIALIZER);
//    }

    static {
        SpiLoader.load(Serializer.class);
    }

    /**
     * 默认序列化器
     */
    private static final Serializer DEFAULT_SERIALIZER = new JdkSerializer();

    public static Serializer getInstance(String key){
        return SpiLoader.getInstance(Serializer.class,key);
    }
}
