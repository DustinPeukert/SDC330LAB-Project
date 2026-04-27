/*
 * Name: Dustin Peukert
 * Date: 4/26/26
 *
 * This interface defines the calculatePay method.
 * It demonstrates interface abstraction because each employee
 * type must calculate pay in its own way.
 */

public interface Payable {
    double calculatePay();
}