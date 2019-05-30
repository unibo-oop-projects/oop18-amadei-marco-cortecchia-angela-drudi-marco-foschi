module jchess_module {
	exports settings;
	exports test;
	exports piece;
	exports gui;
	exports Menu;
	exports logic;
	exports board;
	exports player;

	requires java.desktop;
	requires org.hamcrest.core;
	requires org.junit.jupiter.api;
}