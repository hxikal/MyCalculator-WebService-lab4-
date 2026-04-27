/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/WebService.java to edit this template
 */
package org.mycalculator;

import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

/**
 *
 * @author haikl
 */
@WebService(serviceName = "MyServerCalc")
public class MyServerCalc {

    /**
     * Web service operation
     */
    @WebMethod(operationName = "add")
    public Float add(@WebParam(name = "num1") float num1, @WebParam(name = "num2") float num2) {
        //TODO write your implementation code here:
         return num1 + num2;
    }

    /**
     * Web service operation
     */
    @WebMethod(operationName = "sub")
    public Float sub(@WebParam(name = "num1") float num1, @WebParam(name = "num2") float num2) {
        //TODO write your implementation code here:
        return num1 - num2;
    }

    /**
     * Web service operation
     */
    @WebMethod(operationName = "mult")
    public Float mult(@WebParam(name = "num1") float num1, @WebParam(name = "num2") float num2) {
        //TODO write your implementation code here:
        return num1 * num2;
    }

    /**
     * Web service operation
     */
    @WebMethod(operationName = "div")
    public Float div(@WebParam(name = "num1") float num1, @WebParam(name = "num2") float num2) {
        //TODO write your implementation code here:
         if (num2 == 0) {
         return 0.0f; // avoid error
        }
        return num1 / num2;
    }
    
  
}
