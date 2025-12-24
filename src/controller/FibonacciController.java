package controller;
import model.Fibonacci;
import view.FibonacciView;
import java.util.List;

public class FibonacciController {
    
    private final Fibonacci model;
    private final FibonacciView view;

    public FibonacciController(Fibonacci model, FibonacciView view) {
        this.model = model;
        this.view = view;
    }
    
    public void run() {
        int n = Validation.inputOfFibonacci("Nhap List Fibo: ");
        model.createFibonacciList(n);
        view.displayFibonacci(model.getList());
        view.displayEnd();
    }
    
}