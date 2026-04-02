package com.base.admin;


import com.base.common.security.utils.PasswordUtils;
import com.base.service.TechAssistant2;
import lombok.RequiredArgsConstructor;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = BaseApplication.class)
public class MyTest {
    @Autowired
    private TechAssistant2 assistant2;

    @Test
    public void test01(){
        System.out.println(PasswordUtils.encode("123456"));
    }

}