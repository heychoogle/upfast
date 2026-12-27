package re.delay.upfast.disruptions;

import com.fasterxml.jackson.core.type.TypeReference;
import re.delay.upfast.disruptions.model.*;
import re.delay.upfast.exception.UpfastException;
import re.delay.upfast.internal.UpfastHttpTransport;
import re.delay.upfast.internal.UpfastJsonSerialiser;

import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DisruptionsClient implements AutoCloseable {
	private final UpfastHttpTransport transport;

	public DisruptionsClient(DisruptionsConfig config) {
		this(Objects.requireNonNull(config), HttpClient.newHttpClient(), true);
	}

	public DisruptionsClient(DisruptionsConfig config, HttpClient http) {
		this(Objects.requireNonNull(config), Objects.requireNonNull(http), false);
	}

	DisruptionsClient(DisruptionsConfig config, HttpClient http, boolean closeClient) {
		this.transport = new UpfastHttpTransport(
				http,
				new UpfastJsonSerialiser(),
				config.baseUri(),
				config.apiKey(),
				config.timeout(),
				closeClient
		);
	}

	@Override
	public void close() {
		transport.close();
	}

	public List<StationDisruptions> getStationDisruptions(List<String> crsCodes) {
		return transport.getJson("stations/disruptions", buildCrsMap(crsCodes) , new TypeReference<>() {});
	}

	public List<StationIncidents> getStationIncidents(List<String> crsCodes) {
		return transport.getJson("stations/disruptions/incidents", buildCrsMap(crsCodes), new TypeReference<>() {});
	}

	public List<StationMessages> getStationMessages(List<String> crsCodes) {
		return transport.getJson("stations/disruptions/stationMessages", buildCrsMap(crsCodes), new TypeReference<>() {});
	}

	public IncidentDetails getIncidentDetails(String incidentId) {
		return transport.getJson("disruptions/incidents/" + validateIncidentId(incidentId), new TypeReference<>() {});
	}

	public List<IncidentDetails> searchIncidents(IncidentSearchQuery incidentSearchQuery) {
		Objects.requireNonNull(incidentSearchQuery, "incidentSearchQuery");
		return transport.postJson("disruptions/incidents/search", incidentSearchQuery, new TypeReference<>() {});
	}

	public TocServiceIndicator getTocServiceIndicator(String tocCode) {
		return transport.getJson("tocs/" + validateTocCode(tocCode) + "/serviceIndicators", new TypeReference<>() {});
	}

	public List<TocServiceIndicator> getTocServiceIndicators() {
		return getTocServiceIndicators(List.of());
	}

	public List<TocServiceIndicator> getTocServiceIndicators(List<String> tocCodes) {
		return transport.getJson("tocs/serviceIndicators", buildTocCodeMap(tocCodes), new TypeReference<>() {});
	}

	public List<IptisBulletin> getLatestBulletins() {
		LatestBulletinUri latestBulletinUri = getLatestBulletinsUri();
		validateLatestBulletinUri(latestBulletinUri);
		return transport.getExternalJson(latestBulletinUri.uri(), new TypeReference<>() {});
	}

	public LatestBulletinUri getLatestBulletinsUri() {
		return transport.getJson("bulletins/getLatest", new TypeReference<>() {});
	}

	// if what you want is a raw IPTIS bulletin feed,you should use getLatestBulletins()
	// RDMs /bulletins/search endpoint is a subset of the full feed with exclusion for isAlert=true or category=Fares
	// RDG describe it as:
	// POST /bulletins/search - takes bulletin search criteria and returns all matching bulletins and their details. This excludes automatically generated bulletins
	// GET /bulletins/getLatest - returns a time limited URL [...] JSON file containing all bulletins [...] include automatically generated bulletins which identify services whose operating timetable may change
	public List<IptisBulletin> searchBulletins() {
		return searchBulletins(BulletinSearchQuery.empty());
	}

	public List<IptisBulletin> searchBulletins(BulletinSearchQuery bulletinSearchQuery) {
		Objects.requireNonNull(bulletinSearchQuery, "bulletinSearchQuery");
		return transport.postJson("bulletins/search", bulletinSearchQuery, new TypeReference<>() {});
	}

	private void validateLatestBulletinUri(LatestBulletinUri latestBulletinUri) {
		if(latestBulletinUri == null || latestBulletinUri.uri() == null) {
			throw new UpfastException(-1, null, "Latest bulletin response did not contain a valid bulletinURL");
		}
	}

	private Map<String, String> buildCrsMap(List<String> crsCodes) {
		validateCrsList(crsCodes);
		return Map.of("crsCode", String.join(",", crsCodes));
	}

	private void validateCrsList(List<String> crsCodes) {
		Objects.requireNonNull(crsCodes, "crsCodes");
		if(crsCodes.isEmpty() || crsCodes.size() > 10) {
			throw new IllegalArgumentException("crsCodes must have between 1 and 10 CRS codes");
		}
		for(String crsCode : crsCodes) {
			if (crsCode == null || crsCode.isBlank() || crsCode.length() != 3) {
				throw new IllegalArgumentException("CRS code must be exactly 3 letters");
			}
		}
	}

	private Map<String, String> buildTocCodeMap(List<String> tocCodes) {
		if(tocCodes == null || tocCodes.isEmpty()) {
			return Map.of();
		}
		validateTocCodeList(tocCodes);
		return Map.of("tocCode", String.join(",", tocCodes));
	}

	private void validateTocCodeList(List<String> tocCodes) {
		if(tocCodes.size() > 10) {
			throw new IllegalArgumentException("tocCodes (if present) must have between 1 and 10 TOC codes");
		}
		for(String tocCode : tocCodes) {
			if (tocCode == null || tocCode.isBlank() || tocCode.length() != 2) {
				throw new IllegalArgumentException("TOC codes must be exactly 2 letters");
			}
		}
	}

	private String validateIncidentId(String incidentId) {
		Objects.requireNonNull(incidentId, "incidentId");
		if(incidentId.isBlank()) {
			throw new IllegalArgumentException("Incident ID must be a non-empty string");
		}
		return URLEncoder.encode(incidentId, StandardCharsets.UTF_8);
	}

	private String validateTocCode(String tocCode) {
		Objects.requireNonNull(tocCode, "tocCode");
		if(tocCode.isBlank()) {
			throw new IllegalArgumentException("TOC Code must be a non-empty string");
		}
		if(tocCode.length() != 2) {
			throw new IllegalArgumentException("TOC code must be exactly 2 letters");
		}
		return URLEncoder.encode(tocCode, StandardCharsets.UTF_8);
	}

}

