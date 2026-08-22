package com.yj.yurpc.serializer;

import com.caucho.hessian.io.HessianInput;
import com.caucho.hessian.io.HessianOutput;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.Serializable;

/**
 * Hessian序列化器
 */
public class HessianSerializer implements Serializer{
    @Override
    public <T> byte[] serialize(T object) throws IOException {
        if (object == null) {
            throw new IOException("Cannot serialize null object");
        }
        // 检查对象是否可序列化
        if (!(object instanceof Serializable)) {
            throw new IOException("Object must implement Serializable for Hessian serialization");
        }

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        HessianOutput ho = new HessianOutput(bos);
        ho.writeObject(object);
        ho.flush();
        return bos.toByteArray();
    }

    @Override
    public <T> T deserialize(byte[] bytes, Class<T> classType) throws IOException {
        if (bytes == null || bytes.length == 0) {
            throw new IOException("Cannot deserialize null or empty bytes");
        }

        ByteArrayInputStream bis = new ByteArrayInputStream(bytes);
        HessianInput hi = new HessianInput(bis);

        // Hessian 的 readObject() 不接受类型参数
        Object obj = hi.readObject();

        if (obj == null) {
            return null;
        }

        // 类型检查和转换
        if (classType.isInstance(obj)) {
            return classType.cast(obj);
        }

            throw new IOException("Type mismatch: expected " + classType.getName()
                    + ", got " + obj.getClass().getName());
    }
}
