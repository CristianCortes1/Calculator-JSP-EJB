/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package sessionbean;

import jakarta.ejb.Stateless;

/**
 *
 * @author cristian-cortes
 */
@Stateless
public class CalcBean implements CalcBeanLocal {

    @Override
    public Integer addition(int a, int b) {
        return a + b;
    }

    @Override
    public Integer subtract(int a, int b) {
        return a - b;
    }

    @Override
    public Integer multiply(int a, int b) {
        return a * b;
    }

    @Override
    public Integer divide(int a, int b) {
        return a / b;
    }

    @Override
    public Integer module(int a, int b) {
        return a % b;
    }

    @Override
    public Integer toSquare(int a) {
        return a * a;
    }
}
