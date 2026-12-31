package com.inter;

public class TVCR extends Tv implements IVCR {
	VCR vcr = new VCR();

	public void stop() {
		vcr.stop();
	}

	@Override
	public void play() {

	}

	@Override
	public void reset() {
		vcr.reset();
	}

	@Override
	public int getCounter() {
		return 0;
	}

	@Override
	public void setCounter(int c) {

	}

}
