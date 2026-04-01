FROM eclipse-temurin:17

WORKDIR /app

COPY . .

RUN javac -d . src/main/java/com/bank/user/App.java

CMD ["java", "com.bank.user.App"]