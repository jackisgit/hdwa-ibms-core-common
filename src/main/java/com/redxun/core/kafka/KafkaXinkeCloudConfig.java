package com.redxun.core.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Slf4j
@Configuration
@EnableConfigurationProperties({KafkaXinkeCloudProperties.class})
@ConditionalOnProperty(prefix = "spring.kafka.xinke.cloud", name = "enable", havingValue = "true")
public class KafkaXinkeCloudConfig implements InitializingBean {

    @Value("${spring.kafka.xinke.cloud.consumer.topics}")
    private String topics;

    private final KafkaXinkeCloudProperties properties;

    public KafkaXinkeCloudConfig(KafkaXinkeCloudProperties properties) {
        this.properties = properties;
    }

    //构造消费者属性map，ConsumerConfig中的可配置属性比spring boot自动配置要多
    private Map<String, Object> consumerProperties() {
//        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
        return properties.buildConsumerProperties();
    }

    //创建生产者配置map，ProducerConfig中的可配置属性比spring boot自动配置要多
    private Map<String, Object> producerProperties() {
        return properties.buildProducerProperties();
    }

    /**
     * 不使用spring boot的KafkaAutoConfiguration默认方式创建的DefaultKafkaProducerFactory，重新定义
     *
     * @return
     */
    @Bean("xinkeCloudProduceFactory")
    public DefaultKafkaProducerFactory produceFactory() {
        return new DefaultKafkaProducerFactory(producerProperties());
    }

    /**
     * 不使用spring boot的KafkaAutoConfiguration默认方式创建的KafkaTemplate，重新定义
     *
     * @param xinkeCloudProduceFactory
     * @return
     */
    @Bean(name = "xinkeCloudKafkaTemplate")
    public KafkaTemplate kafkaTemplate(DefaultKafkaProducerFactory xinkeCloudProduceFactory) {
        return new KafkaTemplate(xinkeCloudProduceFactory);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        String topicName = wireTopics();
        System.setProperty("xinkeCloudTopicName", topicName);
        log.info("### set system config xinkeCloudTopic:{}", topicName);
    }

    private String wireTopics() {
        Set<String> topicSet = new HashSet<>();
        topicSet.add(topics);
        return StringUtils.join(topicSet, ",");
    }

}