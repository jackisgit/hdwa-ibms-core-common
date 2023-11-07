//package com.redxun.core.kafka;
//
//import com.alibaba.fastjson.JSONObject;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.kafka.support.SendResult;
//import org.springframework.util.concurrent.ListenableFuture;
//import org.springframework.util.concurrent.ListenableFutureCallback;
//
//import javax.annotation.Resource;
//
//@Configuration
//@Slf4j
//@ConditionalOnProperty(prefix = "spring.kafka.huida", name = "enable", havingValue = "true")
//public class KafkaHuidaProducer {
//
//    @Resource
//    private KafkaTemplate<String, Object> huidaKafkaTemplate;
//
//    public void send(String topic, Object message) {
//        //发送消息
//        ListenableFuture<SendResult<String, Object>> future = huidaKafkaTemplate.send(topic, JSONObject.toJSONString(message));
//        future.addCallback(new ListenableFutureCallback<SendResult<String, Object>>() {
//            @Override
//            public void onSuccess(SendResult<String, Object> sendResult) {
//                //成功的处理
//
//            }
//
//            @Override
//            public void onFailure(Throwable throwable) {
//                //发送失败的处理
//                log.info(topic + " - kafka发送消息失败：" + throwable.getMessage());
//            }
//        });
//    }
//
//}