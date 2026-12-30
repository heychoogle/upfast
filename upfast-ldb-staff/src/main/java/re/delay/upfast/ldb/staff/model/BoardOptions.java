package re.delay.upfast.ldb.staff.model;

import re.delay.upfast.internal.UpfastValidation;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public record BoardOptions(
		Integer numRows,
		Integer timeWindow,
		String filterCrs,
		String filterType,
		String filterToc,
		Set<ServiceMode> services,
		Boolean getNonPassengerServices
) {

	public BoardOptions {
		if (numRows != null && (numRows <= 0 || numRows >= 150)) {
			throw new IllegalArgumentException("numRows must be between 1 and 149");
		}
		if (timeWindow != null && (timeWindow < -120 || timeWindow > 1440)) {
			throw new IllegalArgumentException("timeWindow must be between -120 and 1440");
		}
		if (filterCrs != null) {
			UpfastValidation.requireCrs(filterCrs, "filterCrs");
		}
		if (filterType != null && !filterType.equals("to") && !filterType.equals("from")) {
			throw new IllegalArgumentException("filterType must be \"to\" or \"from\"");
		}
		if (filterToc != null) {
			UpfastValidation.requireToc(filterToc, "filterToc");
		}
		if (services == null || services.isEmpty()) {
			services = null;
		} else {
			EnumSet<ServiceMode> copy = EnumSet.noneOf(ServiceMode.class);
			for (ServiceMode mode : services) {
				if (mode == null) {
					throw new IllegalArgumentException("services must not contain null");
				}
				copy.add(mode);
			}
			services = Collections.unmodifiableSet(copy);
		}
	}

	public Map<String, String> toQueryParams() {
		Map<String, String> params = new LinkedHashMap<>();
		if (numRows != null) params.put("numRows", numRows.toString());
		if (timeWindow != null) params.put("timeWindow", timeWindow.toString());
		if (filterCrs != null) params.put("filterCRS", filterCrs);
		if (filterType != null) params.put("filterType", filterType);
		if (filterToc != null) params.put("filterTOC", filterToc);
		if (services != null) {
			String codes = services.stream()
					.map(ServiceMode::code)
					.collect(Collectors.joining());
			params.put("services", codes);
		}
		if (getNonPassengerServices != null) {
			params.put("getNonPassengerServices", getNonPassengerServices.toString());
		}
		return Collections.unmodifiableMap(params);
	}

	public static BoardOptions empty() {
		return builder().build();
	}

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {
		private Integer numRows;
		private Integer timeWindow;
		private String filterCrs;
		private String filterType;
		private String filterToc;
		private Set<ServiceMode> services;
		private Boolean getNonPassengerServices;

		private Builder() {}

		public Builder numRows(Integer numRows) {
			this.numRows = numRows;
			return this;
		}

		public Builder timeWindow(Integer timeWindow) {
			this.timeWindow = timeWindow;
			return this;
		}

		public Builder filterCrs(String filterCrs) {
			this.filterCrs = filterCrs;
			return this;
		}

		public Builder filterType(String filterType) {
			this.filterType = filterType;
			return this;
		}

		public Builder filterToc(String filterToc) {
			this.filterToc = filterToc;
			return this;
		}

		public Builder services(ServiceMode... services) {
			this.services = (services == null || services.length == 0)
					? null
					: new LinkedHashSet<>(Arrays.asList(services));
			return this;
		}

		public Builder services(Collection<ServiceMode> services) {
			this.services = (services == null || services.isEmpty())
					? null
					: new LinkedHashSet<>(services);
			return this;
		}

		public Builder getNonPassengerServices(Boolean getNonPassengerServices) {
			this.getNonPassengerServices = getNonPassengerServices;
			return this;
		}

		public BoardOptions build() {
			return new BoardOptions(numRows, timeWindow, filterCrs, filterType, filterToc, services, getNonPassengerServices);
		}
	}
}