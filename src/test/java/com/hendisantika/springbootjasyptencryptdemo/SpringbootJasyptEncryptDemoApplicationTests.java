package com.hendisantika.springbootjasyptencryptdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class SpringbootJasyptEncryptDemoApplicationTests {

    @Value("${userdemo.name}")
    private String username;

    @Value("${usercity.name}")
    private String cityname;

    @Test
    void contextLoads() {
    }

    @Test
    void shouldDecryptEncryptedProperties() {
        assertThat(username).isEqualTo("uzumakinaruto");
        assertThat(cityname).isEqualTo("bandung");
    }

}
