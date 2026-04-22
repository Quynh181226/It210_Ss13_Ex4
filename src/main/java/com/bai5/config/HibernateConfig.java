package com.bai5.config;

import com.bai5.model.BenhNhan;
import com.bai5.model.DonThuoc;
import com.bai5.model.Thuoc;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

@org.springframework.context.annotation.Configuration
public class HibernateConfig {

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    @Bean
    public SessionFactory sessionFactory() {
        Configuration cfg = new Configuration();

        // Kết nối DB
        cfg.setProperty("hibernate.connection.driver_class", "com.mysql.cj.jdbc.Driver");
        cfg.setProperty("hibernate.connection.url", url);
        cfg.setProperty("hibernate.connection.username", username);
        cfg.setProperty("hibernate.connection.password", password);

        // Dialect
        cfg.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        // Hiển thị SQL trong console (tiện debug)
        cfg.setProperty("hibernate.show_sql", "true");
        cfg.setProperty("hibernate.format_sql", "true");

        // Đăng ký các Entity
        cfg.addAnnotatedClass(BenhNhan.class);
        cfg.addAnnotatedClass(Thuoc.class);
        cfg.addAnnotatedClass(DonThuoc.class);

        return cfg.buildSessionFactory(
                new StandardServiceRegistryBuilder()
                        .applySettings(cfg.getProperties())
                        .build()
        );
    }
}