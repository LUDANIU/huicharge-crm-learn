package com.huicharge.huichargecrm.rpc;

import com.ludaniu.common.Invocation;
import com.ludaniu.common.NettyHeader;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;

/**
 * @author 鲁昊天
 * @version 1.0
 * @BelongsProject:huicharge-crm-learn
 * @BelongsPackage:com.huicharge.huichargecrm.rpc
 * @Description <p>
 * <strong>提供者：</strong>(业务组提供)
 * <p>
 * <strong>使用者：</strong>(使用业务组，若分方法描述可省略此项)
 * <p>
 * <strong>设计状态：</strong>(支出接口类设计阶段：总体，详细)
 * <p>
 * @CreatTime 2025-0422  20:28
 **/
public class   ServerRequestHandler  extends ChannelInboundHandlerAdapter {
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
        //1,读取
        ByteBuf bf=(ByteBuf)msg;
        ByteBuf sendBf = bf.copy();
        if(bf.readableBytes()>100){
            byte[] bytes=new byte[100];
            bf.readBytes(bytes);
            ByteArrayInputStream bis=new ByteArrayInputStream(bytes);
            ObjectInputStream ois=new ObjectInputStream(bis);
            NettyHeader header=(NettyHeader)ois.readObject();
            System.out.println("header的len："+header.getDataLen());
            System.out.println("header的getRequestID："+header.getRequestID());
            if(bf.readableBytes()>=header.getDataLen()){
                byte[] data=new byte[(int)header.getDataLen()];
                bf.readBytes(data);
                bis=new ByteArrayInputStream(data);
                ois=new ObjectInputStream(bis);
                Invocation invocation =(Invocation)ois.readObject();
                System.out.println("invocation的interfaceName："+invocation.getInterfaceName());
                System.out.println("invocation的methodName："+invocation.getMethodName());
                System.out.println("invocation的res："+invocation.getRes());
            }
        }
        ChannelFuture channelFuture = ctx.writeAndFlush(sendBf);
        channelFuture.sync();
    }
}
