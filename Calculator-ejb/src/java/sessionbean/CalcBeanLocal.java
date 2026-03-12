/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package sessionbean;

import jakarta.ejb.Local;

/**
 *
 * @author cristian-cortes
 */
@Local
public interface CalcBeanLocal {

    Integer addition(int a, int b);

    Integer subtract(int a, int b);
    Integer multiply(int a, int b);
    Integer divide(int a, int b);
    Integer module(int a, int b);
    Integer toSquare(int a);

}
