package com.itheima.publisher;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

@SpringBootTest
public class SpringAmqpTest {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    public void testSimpleQueue(){
        // 队列名
        String queueName = "simple.queue";
        // 消息
        String message = "hello, spring amqp!";
        // 发送消息
        rabbitTemplate.convertAndSend(queueName, message);
    }

    @Test
    public void testWorkQueue(){
        // 队列名
        String queueName = "work.queue";
        // 消息
        for (int i = 1; i <= 20; i++) {
            String message = "hello, spring amqp_" + i;
            // 发送消息
            rabbitTemplate.convertAndSend(queueName, message);
        }
    }

    @Test
    public void testFanoutExchange(){
        // 交换机名
        String exchangeName = "hmall.fanout";
        // 消息
        String message = "hello, everyone!";
        // 发送消息
        rabbitTemplate.convertAndSend(exchangeName, "", message);
    }

    @Test
    public void testDirectExchange(){
        // 交换机名
        String exchangeName = "hmall.direct";
        // 消息
        String message = "hello, everyone!";
        // 发送消息
        rabbitTemplate.convertAndSend(exchangeName, "yellow", message);
    }

    @Test
    public void testTopicExchange(){
        // 交换机名
        String exchangeName = "hmall.topic";
        // 消息
        String message = "hello, everyone!";
        // 发送消息
        rabbitTemplate.convertAndSend(exchangeName, "!fnaifnng.weather", message);
    }

    @Test
    public void testSendMap(){
        // 准备消息
        Map<String, Object> msg = new HashMap<>();
        msg.put("name", "tom");
        msg.put("age", 18);
        // 如果发送非String类型的消息，会将其序列化（JDK默认转化 objectOutputStream + writeObject）为字节放入队列。格式及其不友好，可读性很差、消息体积非常大。
        // 消费者从队列拿到消息时，再将其反序列化(objectInputStream + readObject)为原始消息
        rabbitTemplate.convertAndSend("object.queue", msg);
    }
}
