package jp.go.test.testapi;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;

import org.springframework.web.WebApplicationInitializer;

import com.twelvemonkeys.servlet.image.IIOProviderContextListener;
public class TestApiInitializer implements WebApplicationInitializer  {

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		servletContext.addListener(IIOProviderContextListener.class);		
	}

}
