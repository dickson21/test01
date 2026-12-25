Subject : spring boot database configuration
Created : 20211107
Author : dicckson.cheng
Status : OK
Source : 
 subject : sb crudrepo exmple (h2 file database)
 path = java/database/h2/spring-boot-demo
Detail :
spring.jpa.hibernate.ddl-auto = -
- drop table if exist
- create table if not exist


-- output --
----------------------------------------
-- 20211107 11:04 --
/\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
\\/  ___)| |_)| | | | | || (_| |  ) ) ) )
 '  |____| .__|_| |_|_| |_\__, | / / / /
=========|_|==============|___/=/_/_/_/
:: Spring Boot ::        (v2.0.1.RELEASE)
2021-11-07 11:42:20.243  INFO 4767 --- [  restartedMain] com.concretepage.MyApplication           : Starting MyApplication on MBA-319-16s-MacBook-Air.

local with PID 4767 (/Users/dickson.cheng/myprogram/java/database/h2/spring-boot-demo/target/classes started by dickson.cheng in /Users/dickson.cheng/
myprogram/java/database/h2/spring-boot-demo)
2021-11-07 11:42:20.247  INFO 4767 --- [  restartedMain] com.concretepage.MyApplication           : No active profile set, falling back to default pro
files: default
2021-11-07 11:42:20.312  INFO 4767 --- [  restartedMain] ConfigServletWebServerApplicationContext : Refreshing org.springframework.boot.web.servlet.co
ntext.AnnotationConfigServletWebServerApplicationContext@7f4ea348: startup date [Sun Nov 07 11:42:20 HKT 2021]; root of context hierarchy
2021-11-07 11:42:21.850  INFO 4767 --- [  restartedMain] trationDelegate$BeanPostProcessorChecker : Bean 'org.springframework.transaction.annotation.P
roxyTransactionManagementConfiguration' of type [org.springframework.transaction.annotation.ProxyTransactionManagementConfiguration$$EnhancerBySpringC
GLIB$$3b8ca404] is not eligible for getting processed by all BeanPostProcessors (for example: not eligible for auto-proxying)
2021-11-07 11:42:22.286  INFO 4767 --- [  restartedMain] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port(s): 8080 (http)
2021-11-07 11:42:22.322  INFO 4767 --- [  restartedMain] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
2021-11-07 11:42:22.323  INFO 4767 --- [  restartedMain] org.apache.catalina.core.StandardEngine  : Starting Servlet Engine: Apache Tomcat/8.5.29
2021-11-07 11:42:22.343  INFO 4767 --- [ost-startStop-1] o.a.catalina.core.AprLifecycleListener   : The APR based Apache Tomcat Native library which a
llows optimal performance in production environments was not found on the java.library.path: [/Users/dickson.cheng/Library/Java/Extensions:/Library/Ja
va/Extensions:/Network/Library/Java/Extensions:/System/Library/Java/Extensions:/usr/lib/java:.]
2021-11-07 11:42:22.453  INFO 4767 --- [ost-startStop-1] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring embedded WebApplicationContext
2021-11-07 11:42:22.453  INFO 4767 --- [ost-startStop-1] o.s.web.context.ContextLoader            : Root WebApplicationContext: initialization complet
ed in 2143 ms
2021-11-07 11:42:22.680  INFO 4767 --- [ost-startStop-1] o.s.b.w.servlet.ServletRegistrationBean  : Servlet dispatcherServlet mapped to [/]
2021-11-07 11:42:22.681  INFO 4767 --- [ost-startStop-1] o.s.b.w.servlet.ServletRegistrationBean  : Servlet webServlet mapped to [/h2-console/*]
2021-11-07 11:42:22.692  INFO 4767 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'characterEncodingFilter' to: [/*]
2021-11-07 11:42:22.693  INFO 4767 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'hiddenHttpMethodFilter' to: [/*]
2021-11-07 11:42:22.693  INFO 4767 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'httpPutFormContentFilter' to: [/*
]
2021-11-07 11:42:22.693  INFO 4767 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'requestContextFilter' to: [/*]
2021-11-07 11:42:23.053  INFO 4767 --- [  restartedMain] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Starting...
2021-11-07 11:42:23.310  INFO 4767 --- [  restartedMain] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Start completed.
2021-11-07 11:42:23.394  INFO 4767 --- [  restartedMain] j.LocalContainerEntityManagerFactoryBean : Building JPA container EntityManagerFactory for pe
rsistence unit 'default'
2021-11-07 11:42:23.430  INFO 4767 --- [  restartedMain] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [
        name: default
        ...]
2021-11-07 11:42:23.516  INFO 4767 --- [  restartedMain] org.hibernate.Version                    : HHH000412: Hibernate Core {5.4.0.Final}
2021-11-07 11:42:23.519  INFO 4767 --- [  restartedMain] org.hibernate.cfg.Environment            : HHH000206: hibernate.properties not found
2021-11-07 11:42:23.702  INFO 4767 --- [  restartedMain] o.hibernate.annotations.common.Version   : HCANN000001: Hibernate Commons Annotations {5.1.0.
Final}
2021-11-07 11:42:23.900  INFO 4767 --- [  restartedMain] org.hibernate.dialect.Dialect            : HHH000400: Using dialect: org.hibernate.dialect.H2
Dialect
2021-11-07 11:42:24.671 DEBUG 4767 --- [  restartedMain] org.hibernate.SQL                        :

    drop table articles if exists
2021-11-07 11:42:24.691 DEBUG 4767 --- [  restartedMain] org.hibernate.SQL                        :

    create table articles (
       article_id bigint generated by default as identity,
        category varchar(255),
        title varchar(255),
        primary key (article_id)
    )

2021-11-07 11:42:24.709  INFO 4767 --- [  restartedMain] o.h.t.schema.internal.SchemaCreatorImpl  : HHH000476: Executing import script 'org.hibernate.
tool.schema.internal.exec.ScriptSourceInputNonExistentImpl@3ec412d6'
2021-11-07 11:42:24.711  INFO 4767 --- [  restartedMain] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000490: Using JtaPlatform implementation: [org.
hibernate.engine.transaction.jta.platform.internal.NoJtaPlatform]
2021-11-07 11:42:24.714  INFO 4767 --- [  restartedMain] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persisten
ce unit 'default'
2021-11-07 11:42:25.297  INFO 4767 --- [  restartedMain] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/**/favicon.ico] onto handler of
type [class org.springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-11-07 11:42:25.681  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerAdapter : Looking for @ControllerAdvice: org.springframework
.boot.web.servlet.context.AnnotationConfigServletWebServerApplicationContext@7f4ea348: startup date [Sun Nov 07 11:42:20 HKT 2021]; root of context hi
erarchy
2021-11-07 11:42:25.744  WARN 4767 --- [  restartedMain] aWebConfiguration$JpaWebMvcConfiguration : spring.jpa.open-in-view is enabled by default. The
refore, database queries may be performed during view rendering. Explicitly configure spring.jpa.open-in-view to disable this warning
2021-11-07 11:42:25.809  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article/{id}],methods=[GET]}" onto
 public org.springframework.http.ResponseEntity<com.concretepage.entity.Article> com.concretepage.controller.ArticleController.getArticleById(java.lan
g.Integer)
2021-11-07 11:42:25.811  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/articles],methods=[GET]}" onto pub
lic org.springframework.http.ResponseEntity<java.util.List<com.concretepage.entity.Article>> com.concretepage.controller.ArticleController.getAllArtic
les()
2021-11-07 11:42:25.812  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article],methods=[POST]}" onto pub
lic org.springframework.http.ResponseEntity<java.lang.Void> com.concretepage.controller.ArticleController.addArticle(com.concretepage.entity.Article,o
rg.springframework.web.util.UriComponentsBuilder)
2021-11-07 11:42:25.812  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article],methods=[PUT]}" onto publ
ic org.springframework.http.ResponseEntity<com.concretepage.entity.Article> com.concretepage.controller.ArticleController.updateArticle(com.concretepa
ge.entity.Article)
2021-11-07 11:42:25.817  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article/{id}],methods=[DELETE]}" o
nto public org.springframework.http.ResponseEntity<java.lang.Void> com.concretepage.controller.ArticleController.deleteArticle(java.lang.Integer)
2021-11-07 11:42:25.822  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/error]}" onto public org.springframewor
k.http.ResponseEntity<java.util.Map<java.lang.String, java.lang.Object>> org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController
.error(javax.servlet.http.HttpServletRequest)
2021-11-07 11:42:25.825  INFO 4767 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/error],produces=[text/html]}" onto publ
ic org.springframework.web.servlet.ModelAndView org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController.errorHtml(javax.servlet.
http.HttpServletRequest,javax.servlet.http.HttpServletResponse)
2021-11-07 11:42:25.886  INFO 4767 --- [  restartedMain] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/webjars/**] onto handler of type
 [class org.springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-11-07 11:42:25.889  INFO 4767 --- [  restartedMain] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/**] onto handler of type [class
org.springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-11-07 11:42:26.230  INFO 4767 --- [  restartedMain] o.s.b.d.a.OptionalLiveReloadServer       : LiveReload server is running on port 35729
2021-11-07 11:42:26.487  INFO 4767 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Registering beans for JMX exposure on startup
2021-11-07 11:42:26.489  INFO 4767 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Bean with name 'dataSource' has been autodetected
for JMX exposure
2021-11-07 11:42:26.489  INFO 4767 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Bean with name 'dataSource' has been autodetected
for JMX exposure
2021-11-07 11:42:26.495  INFO 4767 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Located MBean 'dataSource': registering with JMX s
erver as MBean [com.zaxxer.hikari:name=dataSource,type=HikariDataSource]
2021-11-07 11:42:26.549  INFO 4767 --- [  restartedMain] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 8080 (http) with contex
t path ''
2021-11-07 11:42:26.562  INFO 4767 --- [  restartedMain] com.concretepage.MyApplication           : Started MyApplication in 21.772 seconds (JVM runni
ng for 22.496)
2021-11-07 11:43:06.563  INFO 4767 --- [nio-8080-exec-1] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring FrameworkServlet 'dispatcherSe
rvlet'
2021-11-07 11:43:06.563  INFO 4767 --- [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : FrameworkServlet 'dispatcherServlet': initializati
on started
2021-11-07 11:43:06.601  INFO 4767 --- [nio-8080-exec-1] o.s.web.servlet.DispatcherServlet        : FrameworkServlet 'dispatcherServlet': initializati
on completed in 38 ms
2021-11-07 11:43:06.705 DEBUG 4767 --- [nio-8080-exec-1] org.hibernate.SQL                        :
    select
        article0_.article_id as article_1_0_0_,
        article0_.category as category2_0_0_,
        article0_.title as title3_0_0_
    from
        articles article0_
    where
        article0_.article_id=?
2021-11-07 11:43:06.718 TRACE 4767 --- [nio-8080-exec-1] o.h.type.descriptor.sql.BasicBinder      : binding parameter [1] as [BIGINT] - [1]
2021-11-07 11:43:06.760 ERROR 4767 --- [nio-8080-exec-1] o.a.c.c.C.[.[.[/].[dispatcherServlet]    : Servlet.service() for servlet [dispatcherServlet]
in context with path [] threw exception [Request processing failed; nested exception is java.util.NoSuchElementException: No value present] with root
cause

C2021-11-07 11:47:24.889  INFO 4767 --- [      Thread-10] ConfigServletWebServerApplicationContext : Closing org.springframework.boot.web.servlet.context.AnnotationConfigServletWebServer
ApplicationContext@7f4ea348: startup date [Sun Nov 07 11:42:20 HKT 2021]; root of context hierarchy
2021-11-07 11:47:24.895  INFO 4767 --- [      Thread-10] o.s.j.e.a.AnnotationMBeanExporter        : Unregistering JMX-exposed beans on shutdown
2021-11-07 11:47:24.902  INFO 4767 --- [      Thread-10] o.s.j.e.a.AnnotationMBeanExporter        : Unregistering JMX-exposed beans
2021-11-07 11:47:24.904  INFO 4767 --- [      Thread-10] j.LocalContainerEntityManagerFactoryBean : Closing JPA EntityManagerFactory for persistence unit 'default'
2021-11-07 11:47:24.904  INFO 4767 --- [      Thread-10] .SchemaDropperImpl$DelayedDropActionImpl : HHH000477: Starting delayed evictData of schema as part of SessionFactory shut-down'
2021-11-07 11:47:24.905 DEBUG 4767 --- [      Thread-10] org.hibernate.SQL                        :

    drop table articles if exists
2021-11-07 11:47:24.930 ERROR 4767 --- [      Thread-10] .SchemaDropperImpl$DelayedDropActionImpl : HHH000478: Unsuccessful:
    drop table articles if exists
2021-11-07 11:47:24.932  WARN 4767 --- [      Thread-10] o.h.engine.jdbc.spi.SqlExceptionHelper   : SQL Error: 90121, SQLState: 90121
2021-11-07 11:47:24.933 ERROR 4767 --- [      Thread-10] o.h.engine.jdbc.spi.SqlExceptionHelper   : Database is already closed (to disable automatic closing at VM shutdown, add ";DB_CLOSE
_ON_EXIT=FALSE" to the db URL) [90121-200]
2021-11-07 11:47:24.935  WARN 4767 --- [      Thread-10] o.s.b.f.support.DisposableBeanAdapter    : Invocation of destroy method failed on bean with name 'entityManagerFactory': org.hiber
nate.exception.JDBCConnectionException: Unable to release JDBC Connection used for DDL execution
2021-11-07 11:47:24.938  INFO 4767 --- [      Thread-10] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Shutdown initiated...
2021-11-07 11:47:25.233  INFO 4767 --- [      Thread-10] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Shutdown completed.


2021-11-07 12:01:44.234  INFO 4865 --- [  restartedMain] com.concretepage.MyApplication           : No active profile set, falling back to default profiles: default

2021-11-07 12:01:44.310  INFO 4865 --- [  restartedMain] ConfigServletWebServerApplicationContext : Refreshing org.springframework.boot.web.servlet.context.Annotation
ConfigServletWebServerApplicationContext@130ef7f1: startup date [Sun Nov 07 12:01:44 HKT 2021]; root of context hierarchy
2021-11-07 12:01:46.107  INFO 4865 --- [  restartedMain] trationDelegate$BeanPostProcessorChecker : Bean 'org.springframework.transaction.annotation.ProxyTransactionM
anagementConfiguration' of type [org.springframework.transaction.annotation.ProxyTransactionManagementConfiguration$$EnhancerBySpringCGLIB$$d45af60b] is not eligible
for getting processed by all BeanPostProcessors (for example: not eligible for auto-proxying)
2021-11-07 12:01:46.535  INFO 4865 --- [  restartedMain] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat initialized with port(s): 8080 (http)
2021-11-07 12:01:46.567  INFO 4865 --- [  restartedMain] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
2021-11-07 12:01:46.568  INFO 4865 --- [  restartedMain] org.apache.catalina.core.StandardEngine  : Starting Servlet Engine: Apache Tomcat/8.5.29
2021-11-07 12:01:46.585  INFO 4865 --- [ost-startStop-1] o.a.catalina.core.AprLifecycleListener   : The APR based Apache Tomcat Native library which allows optimal pe
rformance in production environments was not found on the java.library.path: [/Users/dickson.cheng/Library/Java/Extensions:/Library/Java/Extensions:/Network/Library/J
ava/Extensions:/System/Library/Java/Extensions:/usr/lib/java:.]
2021-11-07 12:01:46.699  INFO 4865 --- [ost-startStop-1] o.a.c.c.C.[Tomcat].[localhost].[/]       : Initializing Spring embedded WebApplicationContext
2021-11-07 12:01:46.699  INFO 4865 --- [ost-startStop-1] o.s.web.context.ContextLoader            : Root WebApplicationContext: initialization completed in 2393 ms
2021-11-07 12:01:46.924  INFO 4865 --- [ost-startStop-1] o.s.b.w.servlet.ServletRegistrationBean  : Servlet dispatcherServlet mapped to [/]
2021-11-07 12:01:46.926  INFO 4865 --- [ost-startStop-1] o.s.b.w.servlet.ServletRegistrationBean  : Servlet webServlet mapped to [/h2-console/*]
2021-11-07 12:01:46.937  INFO 4865 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'characterEncodingFilter' to: [/*]
2021-11-07 12:01:46.937  INFO 4865 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'hiddenHttpMethodFilter' to: [/*]
2021-11-07 12:01:46.937  INFO 4865 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'httpPutFormContentFilter' to: [/*]
2021-11-07 12:01:46.937  INFO 4865 --- [ost-startStop-1] o.s.b.w.servlet.FilterRegistrationBean   : Mapping filter: 'requestContextFilter' to: [/*]
2021-11-07 12:01:47.265  INFO 4865 --- [  restartedMain] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Starting...
2021-11-07 12:01:47.531  INFO 4865 --- [  restartedMain] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Start completed.
2021-11-07 12:01:47.612  INFO 4865 --- [  restartedMain] j.LocalContainerEntityManagerFactoryBean : Building JPA container EntityManagerFactory for persistence unit '
default'
2021-11-07 12:01:47.651  INFO 4865 --- [  restartedMain] o.hibernate.jpa.internal.util.LogHelper  : HHH000204: Processing PersistenceUnitInfo [
        name: default
        ...]
2021-11-07 12:01:47.741  INFO 4865 --- [  restartedMain] org.hibernate.Version                    : HHH000412: Hibernate Core {5.4.0.Final}
2021-11-07 12:01:47.742  INFO 4865 --- [  restartedMain] org.hibernate.cfg.Environment            : HHH000206: hibernate.properties not found
2021-11-07 12:01:47.929  INFO 4865 --- [  restartedMain] o.hibernate.annotations.common.Version   : HCANN000001: Hibernate Commons Annotations {5.1.0.Final}
2021-11-07 12:01:48.138  INFO 4865 --- [  restartedMain] org.hibernate.dialect.Dialect            : HHH000400: Using dialect: org.hibernate.dialect.H2Dialect
2021-11-07 12:01:48.857 DEBUG 4865 --- [  restartedMain] org.hibernate.SQL                        :

    drop table articles if exists
2021-11-07 12:01:48.866 DEBUG 4865 --- [  restartedMain] org.hibernate.SQL                        :

    create table articles (
       article_id bigint generated by default as identity,
        category varchar(255),
        title varchar(255),
        primary key (article_id)
    )
2021-11-07 12:01:48.888  INFO 4865 --- [  restartedMain] o.h.t.schema.internal.SchemaCreatorImpl  : HHH000476: Executing import script 'org.hibernate.tool.schema.inte
rnal.exec.ScriptSourceInputNonExistentImpl@40af3a12'
2021-11-07 12:01:48.890  INFO 4865 --- [  restartedMain] o.h.e.t.j.p.i.JtaPlatformInitiator       : HHH000490: Using JtaPlatform implementation: [org.hibernate.engine
.transaction.jta.platform.internal.NoJtaPlatform]
2021-11-07 12:01:48.895  INFO 4865 --- [  restartedMain] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default
'
2021-11-07 12:01:49.499  INFO 4865 --- [  restartedMain] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/**/favicon.ico] onto handler of type [class org.
springframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-11-07 12:01:49.904  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerAdapter : Looking for @ControllerAdvice: org.springframework.boot.web.servle
t.context.AnnotationConfigServletWebServerApplicationContext@130ef7f1: startup date [Sun Nov 07 12:01:44 HKT 2021]; root of context hierarchy
2021-11-07 12:01:49.969  WARN 4865 --- [  restartedMain] aWebConfiguration$JpaWebMvcConfiguration : spring.jpa.open-in-view is enabled by default. Therefore, database
 queries may be performed during view rendering. Explicitly configure spring.jpa.open-in-view to disable this warning
2021-11-07 12:01:50.034  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article/{id}],methods=[GET]}" onto public org.spri
ngframework.http.ResponseEntity<com.concretepage.entity.Article> com.concretepage.controller.ArticleController.getArticleById(java.lang.Integer)
2021-11-07 12:01:50.036  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/articles],methods=[GET]}" onto public org.springfr
amework.http.ResponseEntity<java.util.List<com.concretepage.entity.Article>> com.concretepage.controller.ArticleController.getAllArticles()
2021-11-07 12:01:50.037  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article],methods=[POST]}" onto public org.springfr
amework.http.ResponseEntity<java.lang.Void> com.concretepage.controller.ArticleController.addArticle(com.concretepage.entity.Article,org.springframework.web.util.UriC
omponentsBuilder)
2021-11-07 12:01:50.039  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article],methods=[PUT]}" onto public org.springfra
mework.http.ResponseEntity<com.concretepage.entity.Article> com.concretepage.controller.ArticleController.updateArticle(com.concretepage.entity.Article)
2021-11-07 12:01:50.040  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/user/article/{id}],methods=[DELETE]}" onto public org.s
pringframework.http.ResponseEntity<java.lang.Void> com.concretepage.controller.ArticleController.deleteArticle(java.lang.Integer)
2021-11-07 12:01:50.054  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/error],produces=[text/html]}" onto public org.springfra
mework.web.servlet.ModelAndView org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController.errorHtml(javax.servlet.http.HttpServletRequest,javax.se
rvlet.http.HttpServletResponse)
2021-11-07 12:01:50.057  INFO 4865 --- [  restartedMain] s.w.s.m.m.a.RequestMappingHandlerMapping : Mapped "{[/error]}" onto public org.springframework.http.ResponseE
ntity<java.util.Map<java.lang.String, java.lang.Object>> org.springframework.boot.autoconfigure.web.servlet.error.BasicErrorController.error(javax.servlet.http.HttpSe
rvletRequest)
2021-11-07 12:01:50.123  INFO 4865 --- [  restartedMain] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/webjars/**] onto handler of type [class org.spri
ngframework.web.servlet.resource.ResourceHttpRequestHandler]
2021-11-07 12:01:50.123  INFO 4865 --- [  restartedMain] o.s.w.s.handler.SimpleUrlHandlerMapping  : Mapped URL path [/**] onto handler of type [class org.springframew
ork.web.servlet.resource.ResourceHttpRequestHandler]
2021-11-07 12:01:50.490  INFO 4865 --- [  restartedMain] o.s.b.d.a.OptionalLiveReloadServer       : LiveReload server is running on port 35729
2021-11-07 12:01:50.766  INFO 4865 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Registering beans for JMX exposure on startup
2021-11-07 12:01:50.771  INFO 4865 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Bean with name 'dataSource' has been autodetected for JMX exposure
2021-11-07 12:01:50.783  INFO 4865 --- [  restartedMain] o.s.j.e.a.AnnotationMBeanExporter        : Located MBean 'dataSource': registering with JMX server as MBean [
com.zaxxer.hikari:name=dataSource,type=HikariDataSource]
2021-11-07 12:01:50.838  INFO 4865 --- [  restartedMain] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port(s): 8080 (http) with context path ''
2021-11-07 12:01:50.857  INFO 4865 --- [  restartedMain] com.concretepage.MyApplication           : Started MyApplication in 22.082 seconds (JVM running for 22.987)
