package org.ioopm.calculator.ast;

public class Variable extends Atom{
    private String name = null;

    public Variable(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public int getPriority(){
        return 100;
    }

    @Override
    public boolean equals(Object other) {
        if (other instanceof Variable) {
            return this.equals((Variable) other);
        } else {
            return false;
        }
    }

    public boolean equals(Variable other) {
        return this.name.equals(other.name);
    }

    @Override
    public SymbolicExpression eval(Environment vars){
        SymbolicExpression result = vars.get(this);
        if(result != null){
            return result;
        }
        return new Variable(this.name);
    }

    @Override
    public int hashCode(){
        return this.name.hashCode();
    }

}