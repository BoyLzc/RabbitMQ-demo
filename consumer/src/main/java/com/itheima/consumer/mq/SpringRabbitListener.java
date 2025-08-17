package com.itheima.consumer.mq;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class SpringRabbitListener {
    @RabbitListener(queues = "simple.queue")
    public void listenSimpleQueueMessage(String msg) {
        log.info("消费者接收到的消息是：{}", msg);
    }

    @RabbitListener(queues = "work.queue")
    public void listenWorkQueueMessage(String msg) throws InterruptedException {
        log.info("消费者1.接收到消息是：{}", msg);
        Thread.sleep(25); // 一秒钟40 条
    }

    @RabbitListener(queues = "work.queue")
    public void listenWorkQueueMessageTwo(String msg) throws InterruptedException {
        log.info("消费者2.....接收到消息是：{}", msg);
        Thread.sleep(200); // 一秒钟 5条
    }

    @RabbitListener(queues = "fanout.queue1")
    public void listenFanoutQueueMessage(String msg) throws InterruptedException {
        log.info("消费者1监听到 fanout.queue1 的消息是：{}", msg);
    }

    @RabbitListener(queues = "fanout.queue2")
    public void listenFanoutQueueMessageTwo(String msg) throws InterruptedException {
        log.info("消费者2监听到 fanout.queue2 的消息是：{}", msg);
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "direct.queue1"),
            exchange = @Exchange(name = "hmall.direct", type = ExchangeTypes.DIRECT),
            key = {"red", "blue"}
    ))
    public void listenDirectQueueMessage(String msg) throws InterruptedException {
        log.info("消费者1监听到 direct.queue1 的消息是：{}", msg);
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "direct.queue2"),
            exchange = @Exchange(name = "hmall.direct", type = ExchangeTypes.DIRECT),
            key = {"red", "yellow"}
    ))
    public void listenDirectQueueMessageTwo(String msg) throws InterruptedException {
        log.info("消费者2监听到 direct.queue2 的消息是：{}", msg);
    }

    @RabbitListener(queues = "topic.queue1")
    public void listenTopicQueueMessage(String msg) throws InterruptedException {
        log.info("消费者1监听到 topic.queue1 的消息是：{}", msg);
    }

    @RabbitListener(queues = "topic.queue2")
    public void listenTopicQueueMessageTwo(String msg) throws InterruptedException {
        log.info("消费者2监听到 topic.queue2 的消息是：{}", msg);
    }

    @RabbitListener(queues = "object.queue")
    public void listenObjectMessage(Map<String, Object> msg) {
        log.info("消费者接收到object.queue的消息是：{}", msg);
    }
}
