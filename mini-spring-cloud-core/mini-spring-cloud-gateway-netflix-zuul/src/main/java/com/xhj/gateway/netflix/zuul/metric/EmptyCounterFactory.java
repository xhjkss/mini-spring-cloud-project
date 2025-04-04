package com.xhj.gateway.netflix.zuul.metric;

import com.netflix.zuul.monitoring.CounterFactory;

/**
 * EmptyCounterFactory
 *
 * @author XJks
 * @description TODO:监控相关类，目前不是很清楚其作用
 */
public class EmptyCounterFactory extends CounterFactory {
	@Override
	public void increment(String name) {

	}
}
