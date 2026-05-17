package api.base;

import org.testng.annotations.BeforeClass;

import api.testcases.GenerateTokenTest;

public class BaseTest {

    public static String token;

    @BeforeClass
    public void setupToken() {

        GenerateTokenTest gt = new GenerateTokenTest();

        gt.generateToken();

        token = GenerateTokenTest.token;

        System.out.println("Token Generated Successfully From BaseTest");
    }
}