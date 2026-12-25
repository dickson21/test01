package com.javadevmap.basic.ioc;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix="iocfish")
public class IocFish extends IocAnimal{

}
