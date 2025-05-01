import com.huicharge.huichargecrm.rpc.ServerDecoder;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import org.junit.jupiter.api.Test;
import com.huicharge.huichargecrm.rpc.ServerRequestHandler;

import java.net.InetSocketAddress;

/**
 * @author 鲁昊天
 * @date 2024/12/26
 */
public class TestClass {
    @Test
    public void test() {
        NioEventLoopGroup group = new NioEventLoopGroup(20);
        NioEventLoopGroup work=group;
        ServerBootstrap serverBootstrap=new ServerBootstrap();
        ChannelFuture bind = serverBootstrap.group(group, work)
                .channel(NioServerSocketChannel.class)
                .childHandler(new ChannelInitializer<NioSocketChannel>() {
                    @Override
                    protected void initChannel(NioSocketChannel ch) throws Exception {
                        System.out.println("建立了和："+ch.remoteAddress()+"的连接");
                        ChannelPipeline pipeline = ch.pipeline();
                        pipeline.addLast(new ServerDecoder());
                        pipeline.addLast(new ServerRequestHandler());
                    }
                }).bind(new InetSocketAddress("localhost", 9090));
        try {
           bind.sync().channel().closeFuture().sync();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
