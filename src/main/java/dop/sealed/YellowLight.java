package dop.sealed;

//When we implement Sealed Interfaces - Either of the red, yellow, green lights must be sealed, non-sealed or final.
//When you make it as non-sealed classes that can permit any extension - this should be allowed only for experimental purpose
public sealed class YellowLight implements TrafficLight permits FlashingYellowLight {
}
