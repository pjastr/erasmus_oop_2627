package w10_11.records.expr;

import w10_11.records.expr.Expr.Add;
import w10_11.records.expr.Expr.Mul;
import w10_11.records.expr.Expr.Neg;
import w10_11.records.expr.Expr.Num;

public final class Exprs {
    private Exprs() {
    }

    public static int eval(Expr e) {             // recursion over the tree
        return switch (e) {
            case Num(int v) -> v;
            case Add(Expr l, Expr r) -> eval(l) + eval(r);
            case Mul(Expr l, Expr r) -> eval(l) * eval(r);
            case Neg(Expr inner) -> -eval(inner);
        };
    }

    public static String show(Expr e) {
        return switch (e) {
            case Num(int v) -> String.valueOf(v);
            case Add(var l, var r) -> "(" + show(l) + " + " + show(r) + ")";
            case Mul(var l, var r) -> show(l) + " * " + show(r);
            case Neg(var inner) -> "-" + show(inner);
        };
    }

    public static Expr simplify(Expr e) {        // nested patterns: rules on shapes
        return switch (e) {
            case Mul(Num(int v), var r) when v == 1 -> simplify(r);   // 1 * x = x
            case Add(var l, Num(int v)) when v == 0 -> simplify(l);   // x + 0 = x
            case Neg(Neg(var inner)) -> simplify(inner);              // --x = x
            case Add(var l, var r) -> new Add(simplify(l), simplify(r));
            case Mul(var l, var r) -> new Mul(simplify(l), simplify(r));
            case Neg(var inner) -> new Neg(simplify(inner));
            case Num n -> n;
        };
    }
}
