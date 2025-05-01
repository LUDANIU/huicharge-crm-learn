package com.huicharge.huichargecrm.rpc;

import com.ludaniu.common.Packmsg;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;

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
        Packmsg  packmsg = (Packmsg) msg;
        System.out.println("[server read]读取到请求头，id："+packmsg.getHeader().getRequestID());
        System.out.println("[server read]invocation的interfaceName："+packmsg.getInvocation().getInterfaceName());
        System.out.println("[server read]invocation的methodName："+packmsg.getInvocation().getMethodName());
    }
}
