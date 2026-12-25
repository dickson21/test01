package com.javadevmap.basic.ioc;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix="ioctiger")
public class IocTiger extends IocAnimal{

}
