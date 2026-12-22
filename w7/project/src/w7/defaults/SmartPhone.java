package w7.defaults;

public class SmartPhone implements Camera, Phone {
    @Override
    public String describe() {                   // required: two defaults
        return Phone.super.describe()            // InterfaceName.super.method()
                + " with " + Camera.super.describe();
    }
}
// Without describe():
// error: types Camera and Phone are incompatible;
//   class SmartPhone inherits unrelated defaults for describe()
//   from types Camera and Phone
