package re.delay.upfast.ldb.staff.model;

import re.delay.upfast.internal.UpfastValidation;

import java.util.*;
import java.util.stream.Collectors;

public record DepartureOptions(
		Integer timeWindow,
		String filterToc,
		Set<ServiceMode> services
) {

	public DepartureOptions {
		// i think this is the effective range, but it'll accept any value, so holding off on the guard
		//if (timeWindow != null && (timeWindow < -120 || timeWindow > 1440)) {
		//	throw new IllegalArgumentException("timeWindow must be between -120 and 1440");
		//}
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
		if (timeWindow != null) params.put("timeWindow", timeWindow.toString());
		if (filterToc != null) params.put("filterTOC", filterToc);
		if (services != null) {
			String codes = services.stream()
					.map(ServiceMode::code)
					.collect(Collectors.joining());
			params.put("services", codes);
		}
		return Collections.unmodifiableMap(params);
	}

	public static DepartureOptions empty() {
		return builder().build();
	}

	public static Builder builder() {
		return new Builder();
	}

	public static final class Builder {
		private Integer timeWindow;
		private String filterToc; // gets validated but doesn't seem to affect results
		private Set<ServiceMode> services;

		private Builder() {}

		public Builder timeWindow(Integer timeWindow) {
			this.timeWindow = timeWindow;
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


		public DepartureOptions build() {
			return new DepartureOptions(timeWindow, filterToc, services);
		}
	}
}