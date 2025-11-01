package com.company.tests.api;

import com.company.framework.apis.ApiClient;
import com.company.framework.apis.ApiEndPoints;
import org.openqa.selenium.devtools.v129.network.model.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserApiTest {

    @Test
    public void validateUserApi(){
        Response response = new ApiClient().get(ApiEndPoints.USER);
        Assert.assertEquals(response.getStatusCode, 200);
    }
}
