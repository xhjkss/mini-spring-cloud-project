package com.xhj.gateway.netflix.zuul;

/**
 * Route
 *
 * @author XJks
 * @description 路由信息
 */
public class Route {

	private String path;

	private String location;

	public Route(String path, String location) {
		this.path = path;
		this.location = location;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}
}
