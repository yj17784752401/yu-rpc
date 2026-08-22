package com.yj.yurpc.serializer;

import com.esotericsoftware.kryo.Kryo;
import com.esotericsoftware.kryo.io.Input;
import com.esotericsoftware.kryo.io.Output;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/**
 * Kryo序列化器
 */
public class KryoSerializer implements Serializer{
    /**
     * Kryo线程不安全，使用ThreadLocal保证每个线程只有一个Kryo实例
     */
    private static final ThreadLocal<Kryo> KRYO_THREAD_LOCAL = ThreadLocal.withInitial(() -> {
        Kryo kryo = new Kryo();
        //设置动态序列化和反序列化类，不提前注册所有类（可能有安全问题）
        kryo.setRegistrationRequired(false);
        //关闭循环引用检测
        kryo.setReferences(false);
        return kryo;
    });

    @Override
    public <T> byte[] serialize(T obj) throws IOException {
        if (obj == null) {
            throw new IOException("Cannot serialize null object");
        }

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try(Output output = new Output(byteArrayOutputStream)) {
            KRYO_THREAD_LOCAL.get().writeClassAndObject(output, obj);
            output.flush();
            return byteArrayOutputStream.toByteArray();
        }
    }

    @Override
    public <T> T deserialize(byte[] bytes, Class<T> classType) throws IOException {
        if (bytes == null || bytes.length == 0) {
            throw new IOException("Cannot deserialize null or empty bytes");
        }

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
        try(Input input = new Input(byteArrayInputStream)) {
            Object obj = KRYO_THREAD_LOCAL.get().readClassAndObject(input);

            //类型检查和转换
            if(obj == null) {
                return null;
            }

            //使用classType进行类型检查
            if(classType.isInstance(obj)) {
                return classType.cast(obj);
            }

            //类型不匹配，尝试转换
            if (obj != null && classType.isAssignableFrom(obj.getClass())) {
                throw new IOException("Type mismatch: expected " + classType.getName()
                        + ", got " + obj.getClass().getName());
            }
            return (T) obj;
        }
    }
}
