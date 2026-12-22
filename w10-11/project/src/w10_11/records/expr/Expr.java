package w10_11.records.expr;

public sealed interface Expr {                   // an arithmetic expression tree
    record Num(int value) implements Expr { }
    record Add(Expr left, Expr right) implements Expr { }
    record Mul(Expr left, Expr right) implements Expr { }
    record Neg(Expr inner) implements Expr { }
}                                                // nested records: permits not needed
