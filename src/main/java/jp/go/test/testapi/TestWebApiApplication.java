package jp.go.test.testapi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController

public class TestWebApiApplication extends SpringBootServletInitializer {
	@Value("${env.oci_api_host}")
	private static String ociApiHost;
	public static void main(String[] args) throws Exception {

		SpringApplication application = new SpringApplication(TestWebApiApplication.class);
		application.run(args);

	}

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(TestWebApiApplication.class);
    }

    @RequestMapping(value = "test", method = RequestMethod.GET)
    public String getSomething() {
        return "something";
    }
}
