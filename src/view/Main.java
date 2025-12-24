
package view;
import  controller.FibonacciController;
import model.Fibonacci;
import view.FibonacciView;

public class Main {
    
    public static void main(String[] args) {
        Fibonacci model = new Fibonacci();
        FibonacciView view = new FibonacciView();
        FibonacciController contr = new FibonacciController(model, view);
        contr.run();
    }
    
}
