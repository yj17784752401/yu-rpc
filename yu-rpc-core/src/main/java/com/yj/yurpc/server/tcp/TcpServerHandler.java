package com.yj.yurpc.server.tcp;

import com.yj.yurpc.model.RpcRequest;
import com.yj.yurpc.model.RpcResponse;
import com.yj.yurpc.protocol.ProtocolMessage;
import com.yj.yurpc.protocol.ProtocolMessageDecoder;
import com.yj.yurpc.protocol.ProtocolMessageEncoder;
import com.yj.yurpc.protocol.ProtocolMessageTypeEnum;
import com.yj.yurpc.registry.LocalRegistry;
import io.vertx.core.Handler;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.NetSocket;

import java.io.IOException;
import java.lang.reflect.Method;

/**
 * 接收请求，写入响应的方式，反射调用服务实现类
 */
public class TcpServerHandler implements Handler<NetSocket> {
    /**
     * 处理请求
     * @param socket the event to handle
     */
    @Override
    public void handle(NetSocket socket) {
        TcpBufferHandlerWrapper bufferHandlerWrapper = new TcpBufferHandlerWrapper(buffer -> {
            //处理请求代码
        });
        socket.handler(bufferHandlerWrapper);
    }
//    @Override
//    public void handle(NetSocket netSocket) {
//        //处理连接
//        netSocket.handler(buffer -> {
//            //接收请求，解码
//            ProtocolMessage<RpcRequest> protocolMessage;
//            try {
//                protocolMessage = (ProtocolMessage<RpcRequest>) ProtocolMessageDecoder.decode(buffer);
//            } catch (Exception e) {
//                throw new RuntimeException("协议消息解码失败");
//            }
//            RpcRequest rpcRequest = protocolMessage.getBody();
//
//            //处理请求
//            //构造响应结果对象
//            RpcResponse rpcResponse = new RpcResponse();
//            try {
//                //获取要调用的服务实现类，通过反射调用
//                Class<?> implClass = LocalRegistry.get(rpcRequest.getServiceName());
//                Method method = implClass.getMethod(rpcRequest.getMethodName(), rpcRequest.getParameterTypes());
//                Object result = method.invoke(implClass.newInstance(), rpcRequest.getArgs());
//                //封装返回结果
//                rpcResponse.setData(result);
//                rpcResponse.setDataType(method.getReturnType());
//                rpcResponse.setMessage("ok");
//            } catch (Exception e) {
//                e.printStackTrace();
//                rpcResponse.setMessage(e.getMessage());
//                rpcResponse.setException(e);
//            }
//
//            //发送响应，编码
//            ProtocolMessage.Header header = protocolMessage.getHeader();
//            header.setType((byte) ProtocolMessageTypeEnum.RESPONSE.getKey());
//            ProtocolMessage<RpcResponse> responseProtocolMessage = new ProtocolMessage<>(header, rpcResponse);
//
//            try {
//                Buffer encode = ProtocolMessageEncoder.encode(responseProtocolMessage);
//                netSocket.write(encode);
//            } catch (IOException e) {
//                throw new RuntimeException("协议消息编码失败");
//            }
//        });
//    }
}
