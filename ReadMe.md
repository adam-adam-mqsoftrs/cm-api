# Collateral Module: API
> BackEnd logic

## Intro

Collateral Module is used to manage "collaterals". Essentially, think about it as being a set of informations presented in an Excel file with several sheets. User goes throgh a process of collecting informations requiered to defined a collateral. The process is hardcoded and universal (doesn't depened on collateral type). The collected informations are collected based on collateral template (there are around 20 templates). The template configuration is responsibility of Business Admin.  

This API has dedicated Oracle 19c Database Sheme defined.

**Tech Stack**: Java 8.x, Spring Boot 2.x

## Run

> you must set JAVA_HOME to java 1.8

```bash
make run
```

## Build OCI

```bash
make dockerize
```