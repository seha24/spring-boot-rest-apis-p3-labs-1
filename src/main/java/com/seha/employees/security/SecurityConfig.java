package com.seha.employees.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.provisioning.UserDetailsManager;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfig {


    //add support for JDBC [use of custom tables the spring security is waiting for]
    //injecting the DataSource, autoconfigured by spring boot
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {

        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        //query used by spring security framework to retrieve a user by username
        //"select username,password,'true' as enabled from users where username = ?"
        jdbcUserDetailsManager.setUsersByUsernameQuery("select user_id,password,active from system_users where user_id = ?");

        //query used by spring security framework to retrieve roles/authorities by username
        //"select username,authority from authorities where username = ?"
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("select user_id,role from roles where user_id = ?");

        return jdbcUserDetailsManager;
    }




    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity.authorizeHttpRequests(
                configurer -> configurer
                        .requestMatchers(HttpMethod.GET,"/h2-console/**").permitAll()
                        .requestMatchers(HttpMethod.POST,"/h2-console/**").permitAll()
                        .requestMatchers("/docs/**","/swagger-ui/**","/v3/api-docs/**","/swagger-ui.html").permitAll()
                        .requestMatchers(HttpMethod.GET,"/api/employees").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.GET, "/api/employees/**").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.POST,"/api/employees").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.PUT,"/api/employees/**").hasRole("MANAGER")
                        .requestMatchers(HttpMethod.DELETE,"/api/employees/**").hasRole("ADMIN")
        );

        //disable the basics rules of basic authentication which will allow swagger to handle it
        httpSecurity.httpBasic(httpBasicCustomizer -> httpBasicCustomizer.disable());

        //use http basic authentication
        httpSecurity.httpBasic(Customizer.withDefaults());

        //it is not required for stateless rest APIs
        httpSecurity.csrf(csrf->csrf.disable());


        httpSecurity.exceptionHandling(exceptionHandling ->
                        exceptionHandling.authenticationEntryPoint(authenticationEntryPoint())
        );


        //H2 console uses frames
        httpSecurity.headers(headers ->
                headers.frameOptions(frameOptionsConfig -> {frameOptionsConfig.disable();})
        );


        return httpSecurity.build();
    }


    //create an authentication entrypoint, to send http status when user access is refused and to
    //remove certain header like WWW-Authenticate header, which will prevent the browser to handle
    //the authentication and show the pop-up message
    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {

        return (
                request,response,authenticationException)->
        {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");
            response.setHeader("WWW-Authenticate","");
            response.getWriter().write("{\"error\":\"unauthorized access!\"}");
        };

    }


/*
    //add support for JDBC [use of default tables the spring security is waiting for]
    //injecting the DataSource, autoconfigured by spring boot
    @Bean
    public UserDetailsManager userDetailsManager(DataSource dataSource) {
        return new JdbcUserDetailsManager(dataSource);
    }
*/


    /*
    @Bean
    public InMemoryUserDetailsManager userDetailsManager(){

        UserDetails john = User.builder()
                            .username("john")
                            .password("{noop}test123")
                            .roles("EMPLOYEE")
                            .build();

        UserDetails mary = User.builder()
                .username("mary")
                .password("{noop}test123")
                .roles("EMPLOYEE","MANAGER")
                .build();

        UserDetails susan = User.builder()
                .username("susan")
                .password("{noop}test123")
                .roles("EMPLOYEE","MANAGER","ADMIN")
                .build();

        return new InMemoryUserDetailsManager(john,mary,susan);
    }
*/

}




