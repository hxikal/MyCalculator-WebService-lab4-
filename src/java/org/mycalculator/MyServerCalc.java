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
}
