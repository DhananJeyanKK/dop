package dop.sealed;

public sealed interface TrafficLight permits RedLight, GreenLight, YellowLight {
}
