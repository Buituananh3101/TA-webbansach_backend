package com.example.web_ban_sach.config;

import com.example.web_ban_sach.entity.NguoiDung;
import com.example.web_ban_sach.entity.TheLoai;
import jakarta.persistence.EntityManager;
import jakarta.persistence.metamodel.Type;
import org.aspectj.apache.bcel.util.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.data.rest.webmvc.config.RepositoryRestConfigurer;
import org.springframework.http.HttpMethod;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MethodRestConfig implements RepositoryRestConfigurer {

    private String url = "http://localhost:3000"; // port của fe

    @Autowired
    private EntityManager entityManager;

    @Override
    public void configureRepositoryRestConfiguration(RepositoryRestConfiguration config, CorsRegistry cors) {


        //// Fix lỗi ko in ra id khi gọi API
        config.exposeIdsFor(entityManager.getMetamodel().getEntities().stream().map(Type::getJavaType).toArray(Class[]::new));
        //     lấy id cho các entity, các entity được lấy bằng cấu trúc phúc tạp kia, nếu ko thì điền lẻ từng cái cx đc


//        //// CORS : Cho fe gọi be
//        cors.addMapping("/**")
//                .allowedOrigins(url)
//                .allowedMethods("GET", "POST", "PUT", "DELETE");


        //// Disable quyền call API, tắt đi cho dễ test\
//        HttpMethod[] chanCacPhuongThuc = {
//                HttpMethod.POST,
//                HttpMethod.PUT,
//                HttpMethod.DELETE,
//                HttpMethod.PATCH,};
//        disableHttpMethods(TheLoai.class, config, chanCacPhuongThuc);
//
//        HttpMethod[] phuongThucDelete =  {HttpMethod.DELETE};
//        disableHttpMethods(NguoiDung.class, config, phuongThucDelete);

    }

    //-------------
    private void disableHttpMethods(Class c,
                                    RepositoryRestConfiguration config,
                                    HttpMethod[] methods) {
        config.getExposureConfiguration()
                .forDomainType(c)
                .withItemExposure(((metdata, httpMethods) ->  httpMethods.disable(methods)))
                .withCollectionExposure(((metdata, httpMethods) ->  httpMethods.disable(methods)));
    }
}
