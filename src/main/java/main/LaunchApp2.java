package main;


import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.beans.factory.xml.XmlBeanDefinitionReader;

public class LaunchApp2 {

	public static void main(String[] args) {
		DefaultListableBeanFactory beanFactory = new DefaultListableBeanFactory();
		XmlBeanDefinitionReader reader = new XmlBeanDefinitionReader(beanFactory);
		reader.loadBeanDefinitions("applicationConfig.xml");
		Telusko t = beanFactory.getBean(Telusko.class);
		
		Boolean status = t.buyTheCourse(4854.25);
		
		if(status) {
			System.out.println("course enrolled successfully");
		}else {
			System.out.println("course enrolled failed");
		}
	}

}
