
# Java 21 + Tomcat 10.1 environment
FROM tomcat:10.1-jre21-temurin-noble

# Tomcat ke default sample applications remove karo
RUN rm -rf /usr/local/tomcat/webapps/*

# Render ke default port 10000 ke liye Tomcat configure karo
RUN sed -i 's/port="8080"/port="10000"/' /usr/local/tomcat/conf/server.xml

# Apni WAR file ko ROOT application banao
COPY MyWeatherApp.war /usr/local/tomcat/webapps/ROOT.war

# Container ka HTTP port
EXPOSE 10000

# Tomcat start karo
CMD ["catalina.sh", "run"]
