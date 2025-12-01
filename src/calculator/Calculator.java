package calculator;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.layout.GridPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.control.ToggleButton;
import javafx.stage.Stage;

/**
 * {@code Calculator} class: A simple calculator with GUI. Performs basic arithmetic operations, as well as the square
 * root, log (ln), and power. Written in Java using JavaFX for the GUI.
 */
public class Calculator extends Application {
    private VBox main;
    private GridPane gridPane;
    // Results text field
    private TextField textField;

    // Numbers
    private Button zeroBtn, oneBtn, twoBtn, threeBtn, fourBtn, fiveBtn, sixBtn, sevenBtn, eightBtn, nineBtn, dotBtn;

    // Arithmetic ops
    private Button addBtn, subBtn, mulBtn, divBtn, powBtn, equalBtn, sqrtBtn, logBtn, factBtn, recipBtn, signBtn;

    // Memory ops
    private Button mClearBtn, mRecallBtn, mAddBtn, mSubBtn;

    // Other buttons
    private Button clearBtn, txtBtn;
    private ToggleButton reImBtn;

    // Buttons labels
    private final String[] btnLabels = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ".", "+", "-", "*", "/", "**",
            "=", "sqrt", "ln", "x!", "1/x", "+/-", "MC", "MR", "M+", "M-", "AC", "txt", "a+bi"};
    
    // Button size
    private final int BTN_WIDTH = 50;
    private final int BTN_HEIGHT = 25;

    // textField number flag, true if existing, unoperated number is in the field
    private boolean numPresent = false;
    // Imaginary support mode flag (default off)
    private boolean imaginaryOn = false;
    // Operands and memory
    private double x1 = 0;
    private double x1_i = 0;
    private double x2 = 0;
    private double x2_i = 0;
    private boolean ansIm = false; // Imaginary flag for answer
    private double mem = 0;
    private boolean memIm = false; // Imaginary flag for memory
    // Current operator
    private String currOp = "";

    /**
     * Method to prepare the calculator GUI.
     * @param stage GUI Scene (window)
     */
    @Override
    public void start(Stage stage) {
        main = new VBox();
        gridPane = new GridPane();

        // Calculator display, defaults to 0 on startup
        textField = new TextField();
        textField.setText("0");

        // Create buttons (size 50x25)
        zeroBtn = new Button(btnLabels[0]);
        zeroBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        oneBtn = new Button(btnLabels[1]);
        oneBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        twoBtn = new Button(btnLabels[2]);
        twoBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        threeBtn = new Button(btnLabels[3]);
        threeBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        fourBtn = new Button(btnLabels[4]);
        fourBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        fiveBtn = new Button(btnLabels[5]);
        fiveBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        sixBtn = new Button(btnLabels[6]);
        sixBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        sevenBtn = new Button(btnLabels[7]);
        sevenBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        eightBtn = new Button(btnLabels[8]);
        eightBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        nineBtn = new Button(btnLabels[9]);
        nineBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        dotBtn = new Button(btnLabels[10]);
        dotBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        addBtn = new Button(btnLabels[11]);
        addBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        subBtn = new Button(btnLabels[12]);
        subBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        mulBtn = new Button(btnLabels[13]);
        mulBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        divBtn = new Button(btnLabels[14]);
        divBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        powBtn = new Button(btnLabels[15]);
        powBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        equalBtn = new Button(btnLabels[16]);
        equalBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        sqrtBtn = new Button(btnLabels[17]);
        sqrtBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        logBtn = new Button(btnLabels[18]);
        logBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        factBtn = new Button(btnLabels[19]);
        factBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        recipBtn = new Button(btnLabels[20]);
        recipBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        signBtn = new Button(btnLabels[21]);
        signBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        mClearBtn = new Button(btnLabels[22]);
        mClearBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        mRecallBtn = new Button(btnLabels[23]);
        mRecallBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        mAddBtn = new Button(btnLabels[24]);
        mAddBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        mSubBtn = new Button(btnLabels[25]);
        mSubBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        clearBtn = new Button(btnLabels[26]);
        clearBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        txtBtn = new Button(btnLabels[27]);
        txtBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);
        reImBtn = new ToggleButton(btnLabels[28]);
        reImBtn.setPrefSize(BTN_WIDTH, BTN_HEIGHT);

        // Bind actions to the number buttons
        oneBtn.setOnAction(e -> append("1"));
        twoBtn.setOnAction(e -> append("2"));
        threeBtn.setOnAction(e -> append("3"));
        fourBtn.setOnAction(e -> append("4"));
        fiveBtn.setOnAction(e -> append("5"));
        sixBtn.setOnAction(e -> append("6"));
        sevenBtn.setOnAction(e -> append("7"));
        eightBtn.setOnAction(e -> append("8"));
        nineBtn.setOnAction(e -> append("9"));
        zeroBtn.setOnAction(e -> append("0"));
        dotBtn.setOnAction(e -> append("."));

        // Bind actions to operation buttons
        addBtn.setOnAction(e -> setOperator("+"));
        subBtn.setOnAction(e -> setOperator("-"));
        mulBtn.setOnAction(e -> setOperator("*"));
        divBtn.setOnAction(e -> setOperator("/"));
        powBtn.setOnAction(e -> setOperator("**"));
        equalBtn.setOnAction(e -> calculate());
        sqrtBtn.setOnAction(e -> handleSqrt());
        logBtn.setOnAction(e -> handleLog());
        factBtn.setOnAction(e -> handleFactorial());
        recipBtn.setOnAction(e -> handleReciprocal());
        signBtn.setOnAction(e -> handleToggleSign());
        clearBtn.setOnAction(e -> clearAll());
        txtBtn.setOnAction(e -> System.out.println("Result: " + textField.getText()));
        reImBtn.setOnAction(e -> handleReIm());

        // Bind actions to memory operation buttons
        mAddBtn.setOnAction(e -> memoryAdd());
        mSubBtn.setOnAction(e -> memorySubtract());
        mRecallBtn.setOnAction(e -> memoryRecall());
        mClearBtn.setOnAction(e -> memoryClear());

        // Create button grid layout
        gridPane.add(mClearBtn, 0, 0);
        gridPane.add(mRecallBtn, 1, 0);
        gridPane.add(mAddBtn, 2, 0);
        gridPane.add(mSubBtn, 3, 0);
        gridPane.add(divBtn, 4, 0);
        gridPane.add(powBtn, 0, 1);
        gridPane.add(sevenBtn, 1, 1);
        gridPane.add(eightBtn, 2, 1);
        gridPane.add(nineBtn, 3, 1);
        gridPane.add(mulBtn, 4, 1);
        gridPane.add(logBtn, 0, 2);
        gridPane.add(fourBtn, 1, 2);
        gridPane.add(fiveBtn, 2, 2);
        gridPane.add(sixBtn, 3, 2);
        gridPane.add(subBtn, 4, 2);
        gridPane.add(sqrtBtn, 0, 3);
        gridPane.add(oneBtn, 1, 3);
        gridPane.add(twoBtn, 2, 3);
        gridPane.add(threeBtn, 3, 3);
        gridPane.add(addBtn, 4, 3);
        gridPane.add(reImBtn, 0, 4);
        gridPane.add(zeroBtn, 1, 4);
        gridPane.add(dotBtn, 2, 4);
        gridPane.add(signBtn, 3, 4);
        gridPane.add(recipBtn, 4, 4);
        gridPane.add(clearBtn, 0, 5);
        gridPane.add(equalBtn, 2, 5);
        gridPane.add(txtBtn, 3,5);
        gridPane.add(factBtn,4, 5);
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.setPadding(new Insets(10, 10, 10, 10));

        // Prepare window layout for both results field and buttons
        main.setAlignment(Pos.CENTER);
        main.getChildren().addAll(textField,gridPane);
        Scene mainWin = new Scene(main);
        stage.setScene(mainWin);
        stage.setTitle("Calculator v1.1");
        stage.show();
    }

    /**
     * Method adds numbers or decimal point to the calculator display when their respective buttons are pressed.
     * A decimal point will only be added if one isn't already present on the screen.
     * @param str Number or decimal point
     */
    private void append(String str) {
        if (numPresent) {
            // Decimal point already present check
            if (str.equals(".") && textField.getText().contains(".")) {
                return;
            }
            // Add number/decimal pt. to display
            else {
                // Prevents adding another 0 if nothing (0) was on the display
                if (textField.getText().equals("0")) {
                    return;
                }
                else {
                    textField.setText(textField.getText() + str);
                }
            }
        }
        // Display is in cleared/default state ("0")
        else {
            textField.setText(str);
            numPresent = true;
        }
    }

    /**
     * Method to set the operation to be performed. Will store number on the GUI display as the first operand.
     * @param op Arithmetic operation (i.e. +, -, *)
     */
    private void setOperator(String op) {
        currOp = op;
        x1 = Double.parseDouble(textField.getText());
        numPresent=false;
    }

    /**
     * This method handles square root operation for the calculator GUI. Will display 'ERROR' for invalid answers
     * (i.e. negative square root, infinity). Automatically formats to remove any trailing zeros from an integer result.
     *
     */
    private void handleSqrt() {
        try {
            double operand = Double.parseDouble(textField.getText());
            double ans = sqrt(Double.parseDouble(textField.getText()));
            // Infinity and overflow check
            if (Double.isInfinite(ans) || Double.isNaN(ans)) {
                textField.setText("ERROR");
            }
            // Remove trailing zeros from an integer result
            else if (Math.floor(ans) == ans) {
                textField.setText(String.valueOf((int) ans));
            }
            else {
                textField.setText(String.valueOf(ans));
            }
            if (operand<0) {
                textField.setText(textField.getText() + "i");
            }
            // Clear current operands and operation afterward
            currOp = "";
            numPresent = false;
        } catch (Exception e) {
            textField.setText("ERROR");
        }
    }

    /**
     * This method handles the natural log operation for the calculator GUI. Will display 'ERROR' for invalid answers
     * (i.e. ln(-2)). Automatically formats to remove any trailing zeros from an integer result.
     *
     */
    private void handleLog() {
        try {
            double ans = log(Double.parseDouble(textField.getText()));
            if (Double.isInfinite(ans) || Double.isNaN(ans)) {
                textField.setText("ERROR");
            }
            else if (Math.floor(ans) == ans) {
                textField.setText(String.valueOf((int) ans));
            }
            else {
                textField.setText(String.valueOf(ans));
            }
            currOp = "";
            numPresent = false;
        } catch (Exception e) {
            textField.setText("ERROR");
        }
    }

    /**
     * Method handles factorial calculations on the GUI. Only calculates n! if n is an integer between 0-10 (inclusive).
     * Otherwise, an error message will be displayed.
     *
     */
    private void handleFactorial() {
        try {
            // Check if input number is within range
            if (Double.parseDouble((textField.getText()))>=0 && Double.parseDouble((textField.getText()))<11 &&
                    (Math.floor(Double.parseDouble(textField.getText())) == Double.parseDouble(textField.getText()))) {
                double ans = factorial(Double.parseDouble(textField.getText()));
                if (Math.floor(ans) == ans) {
                    textField.setText(String.valueOf((int) ans));
                }
                else {
                    textField.setText(String.valueOf(ans));
                }
            }
            else {
                textField.setText("ERROR");
            }
            currOp = "";
            numPresent = false;
        } catch (Exception e) {
            textField.setText("ERROR");
        }
    }

    /**
     * Method handles reciprocal calculations on the GUI. Will automatically remove trailing zeros from an integer
     * result and display an error for invalid results (divide by zero).
     */
    private void handleReciprocal() {
        try {
            double ans = reciprocal(Double.parseDouble(textField.getText()));
            if (Double.isInfinite(ans) || Double.isNaN(ans)) {
                textField.setText("ERROR");
            }
            else if (Math.floor(ans) == ans) {
                textField.setText(String.valueOf((int) ans));
            }
            else {
                textField.setText(String.valueOf(ans));
            }
            currOp = "";
            numPresent = false;
        } catch (Exception e) {
            textField.setText("ERROR");
        }
    }

    /**
     * Method alternates the sign (+/-) of the number displayed on the GUI.
     */
    private void handleToggleSign() {
        double ans = toggleSign(Double.parseDouble(textField.getText()));
        if (Math.floor(ans) == ans) {
            textField.setText(String.valueOf((int) ans));
        }
        else {
            textField.setText(String.valueOf(ans));
        }
    }

    /**
     * Handles addition (of the number displayed on the GUI screen) to what is currently stored in the calc. memory.
     */
    private void memoryAdd() {
        mem = mem + Double.parseDouble(textField.getText());
        numPresent=false;
    }

    /**
     * Handles subtraction (with the number displayed on the GUI screen) from what is currently in the calc. memory.
     */
    private void memorySubtract() {
        mem = mem - Double.parseDouble(textField.getText());
        numPresent=false;
    }

    /**
     * Method returns the value currently stored in memory to the GUI screen.
     */
    private void memoryRecall() {
        if (Math.floor(mem) == mem) {
            textField.setText(String.valueOf((int) mem));
        }
        else {
            textField.setText(String.valueOf(mem));
        }
    }

    /**
     * Handles memory clearing.
     */
    private void memoryClear() {
        mem=0;
        textField.setText("0");
        numPresent=false;
    }

    /**
     * Clears all current operands and operations, resets calculator to initial state (except for memory storage).
     */
    private void clearAll() {
        x1 = 0;
        x2 = 0;
        numPresent=false;
        currOp="";
        reImBtn.setSelected(false);
        textField.setText("0");
    }

    private void handleReIm() {
        if (!imaginaryOn) {
            reImBtn.setSelected(true);
            imaginaryOn = true;
        }
        else {
            reImBtn.setSelected(false);
            imaginaryOn = false;
        }
    }

    /**
     * Adds two numbers.
     * @param a First operand
     * @param b Second operand
     * @return The result of a+b
     */
    public double add(double a, double b) {
        return a+b;
    }

    /**
     * Subtracts two numbers.
     * @param a First operand
     * @param b Number to subtract from the first operand
     * @return The result of a-b
     */
    public double subtract(double a, double b) {
        return a-b;
    }

    /**
     * Multiplies two numbers.
     * @param a Dividend
     * @param b Second operand
     * @return The result of a*b
     */
    public double multiply(double a, double b) {
        return a*b;
    }

    /**
     * Divides two numbers.
     * @param a Dividend
     * @param b Divisor
     * @return The result of a/b
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException();
        }
        return a/b;
    }

    /**
     * Raises a number to a certain power.
     * @param a Base
     * @param b Exponent (can be fractional)
     * @return The result of a^b
     */
    public double power(double a, double b) {
        return Math.pow(a, b);
    }

    /**
     * Determines the square root of a number by raising it to the power of 1/2.
     * @param a Input number
     * @return The result of sqrt(a)
     */
    public double sqrt(double a) {
        if (a < 0 && !imaginaryOn) {
            throw new ArithmeticException();
        }
        else {
            return Math.pow(Math.abs(a),0.5);
        }
    }

    /**
     * Determines the natural log of a number. Uses change of base (log(x)/log(e)) since ln(x) is not natively supported
     * @param a Input number
     * @return The result of ln(a)
     */
    public double log(double a) {
        if (a <= 0) {
            throw new ArithmeticException();
        }
        return Math.log(a)/Math.log(Math.E);
    }

    /**
     * Computes the factorial of a number using recursion. Note that this function is limited to integers between
     * 0 and 10 (inclusive).
     * @param x Input number
     * @return The result of x! (0 if invalid input/result)
     */
    public double factorial(double x) {
        if (x < 0 || x > 10 || (Math.floor(x) != x)) {
            throw new ArithmeticException();
        }
        if (x>=0 && x<=11) {
            if (x == 0) {
                return 1;
            }
            else {
                return x*factorial(x-1);
            }
        }
        return 0;
    }

    /**
     * Alternates the sign of an input number.
     * @param a Input number
     * @return The input number, opposite sign (-a)
     */
    public double toggleSign(double a) {
        return -a;
    }

    /**
     * Calculates the reciprocal of an input number.
     * @param a Input number
     * @return The result of 1/a
     */
    public double reciprocal(double a) {
        if (a == 0) {
            throw new ArithmeticException();
        }
        return 1/a;
    }

    /**
     * Method handles basic arithmetic calculations for the calculator GUI (called upon pressing the equals button).
     * Will use the number on the GUI display as the second operand.
     */
    private void calculate(){
        try {
            // Set second operand
            x2 = Double.parseDouble(textField.getText());
            // Stores the answer
            double ans = 0;
            switch (currOp) {
                case "+": // Addition
                    ans=add(x1, x2);
                    break;
                case "-": // Subtraction
                    ans=subtract(x1, x2);
                    break;
                case "*": // Multiplication
                    ans=multiply(x1, x2);
                    break;
                case "/": // Division
                    ans=divide(x1, x2);
                    break;
                case "**": // Exponent x1^x2
                    ans=power(x1, x2);
                    break;
                case "": // No operation selected, answer remains the same as displayed
                    ans= x2;
                    break;
            }

            // Shows "ERROR" if answer is invalid/infinite
            if (Double.isInfinite(ans) || Double.isNaN(ans) || (ans>=2147483647) || (ans<=-2147483648)) {
                textField.setText("ERROR");
                currOp = "";
                numPresent = false;
                return;
            }
            x1 = ans;
            numPresent=false;

            // Removes any trailing zeros for integer answers
            if (Math.floor(x1) == x1) {
                textField.setText(String.valueOf((int) x1));
            }
            else {
                textField.setText(String.valueOf(x1));
            }
        } catch (Exception e) {
            textField.setText("ERROR");
        }
    }

    /**
     * This method starts/shows the calculator GUI.
     * @param args Command line arguments (unused)
     */
    public static void main(String[] args) {
        launch(args);
    }
}