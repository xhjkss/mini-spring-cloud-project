package com.xhj.gateway.netflix.zuul.metric;

import com.netflix.zuul.monitoring.Tracer;
import com.netflix.zuul.monitoring.TracerFactory;

/**
 * EmptyTracerFactory
 *
 * @author XJks
 * @description TODO:监控相关类，目前不是很清楚其作用
 */
public class EmptyTracerFactory extends TracerFactory {

	private final EmptyTracer emptyTracer = new EmptyTracer();

	@Override
	public Tracer startMicroTracer(String name) {
		return emptyTracer;
	}

	private static final class EmptyTracer implements Tracer {

		@Override
		public void setName(String name) {
		}

		@Override
		public void stopAndLog() {
		}
	}
}
