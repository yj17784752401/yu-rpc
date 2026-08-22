package com.yj.yurpc.serializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.yj.yurpc.model.RpcRequest;
import com.yj.yurpc.model.RpcResponse;

import java.io.IOException;

/**
 * Json 序列化器
 */
public class JsonSerializer implements Serializer {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    @Override
    public byte[] serialize(Object obj) throws IOException{
        return OBJECT_MAPPER.writeValueAsBytes(obj);
    }

    @Override
    public <T> T deserialize(byte[] bytes, Class<T> classType) throws IOException {
        T obj = OBJECT_MAPPER.readValue(bytes, classType);
        if (obj instanceof RpcRequest){
            return handleRequest((RpcRequest) obj,classType);
        }
        if (obj instanceof RpcResponse){
            return handleResponse((RpcResponse) obj,classType);
        }
        return obj;
    }

    /**
     * 由于Object的原始对象会被擦除，导致反序列化时会被作为LinkedHashMap无法转换成原始对象，因此这里做了特殊处理
     * @param rpcRequest rpc请求
     * @param type 类型
     * @return
     * @param <T>
     * @throws IOException IO异常
     */
    private <T> T handleRequest(RpcRequest rpcRequest, Class<T> type) throws IOException {
        Class<?>[] parameterTypes = rpcRequest.getParameterTypes();
        Object[] args = rpcRequest.getArgs();

        if (args == null){
            return type.cast(rpcRequest);
        }

        //循环处理每个参数的类型
        for (int i = 0; i < parameterTypes.length; i++) {
            Class<?> clazz = parameterTypes[i];
            //如果类型不同，则重新处理一下类型
            if (args[i] != null && !clazz.isAssignableFrom(args[i].getClass())){
                byte[]  argBytes =  OBJECT_MAPPER.writeValueAsBytes(args[i]);
                args[i] = OBJECT_MAPPER.readValue(argBytes,clazz);
            }
        }
        return type.cast(rpcRequest);
    }

    /**
     * 由于Object的原始对象会被擦除，导致反序列化时会被作为LinkedHashMap无法转换成原始对象，因此这里做了特殊处理
     * @param rpcResponse
     * @param type
     * @return
     * @param <T>
     * @throws IOException
     */
    private <T> T handleResponse(RpcResponse rpcResponse, Class<T> type) throws IOException {
        Object data = rpcResponse.getData();

        //1.如果data为null，则直接返回
        if (data == null){
            return type.cast(rpcResponse);
        }

        //2.获取数据类型
        Class<?> dataType = rpcResponse.getDataType();
        if (dataType == null){
            //如果dataType为null,从data判断
            dataType = data.getClass();
            rpcResponse.setDataType(dataType);
        }
        //3.处理类型转换
        //处理响应数据
        byte[] dataBytes = OBJECT_MAPPER.writeValueAsBytes(rpcResponse.getData());
        rpcResponse.setData(OBJECT_MAPPER.readValue(dataBytes,dataType));
        return type.cast(rpcResponse);
    }
}