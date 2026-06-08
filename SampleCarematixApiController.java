import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class SampleCarematixApiController {

    @GetMapping("/patients")
    public PatientPage listPatients(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String status
    ) {
        PatientSummary patient = new PatientSummary(
                UUID.fromString("11111111-1111-1111-1111-111111111111"),
                "Ava Sharma",
                "active",
                "RPM-2201"
        );
        return new PatientPage(page, limit, 1, List.of(patient));
    }

    @GetMapping("/patients/{patientId}")
    public PatientDetail getPatient(@PathVariable UUID patientId) {
        return new PatientDetail(
                patientId,
                "Ava Sharma",
                LocalDate.of(1988, 6, 18),
                "active",
                "RPM-2201",
                List.of("hypertension", "diabetes"),
                Map.of("phone", "+15551234567", "email", "ava@example.com")
        );
    }

    @PostMapping("/patients")
    @ResponseStatus(HttpStatus.CREATED)
    public PatientDetail createPatient(@RequestBody CreatePatientRequest request) {
        return new PatientDetail(
                UUID.randomUUID(),
                request.fullName(),
                request.dateOfBirth(),
                "active",
                request.deviceId(),
                request.conditions(),
                request.contact()
        );
    }

    @PutMapping("/patients/{patientId}")
    public PatientDetail updatePatient(
            @PathVariable UUID patientId,
            @RequestBody UpdatePatientRequest request
    ) {
        return new PatientDetail(
                patientId,
                request.fullName(),
                request.dateOfBirth(),
                request.status(),
                request.deviceId(),
                request.conditions(),
                request.contact()
        );
    }

    @DeleteMapping("/patients/{patientId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void archivePatient(@PathVariable UUID patientId) {
    }

    @GetMapping("/appointments")
    public List<AppointmentResponse> listAppointments(
            @RequestParam(required = false) UUID patientId,
            @RequestParam(required = false) String providerId,
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to
    ) {
        return List.of(new AppointmentResponse(
                UUID.fromString("22222222-2222-2222-2222-222222222222"),
                patientId,
                providerId,
                OffsetDateTime.parse("2026-06-08T10:30:00Z"),
                "scheduled",
                "Video follow-up"
        ));
    }

    @PostMapping("/appointments")
    public ResponseEntity<AppointmentResponse> scheduleAppointment(
            @RequestBody ScheduleAppointmentRequest request
    ) {
        AppointmentResponse response = new AppointmentResponse(
                UUID.randomUUID(),
                request.patientId(),
                request.providerId(),
                request.startsAt(),
                "scheduled",
                request.reason()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/appointments/{appointmentId}/status")
    public AppointmentResponse updateAppointmentStatus(
            @PathVariable UUID appointmentId,
            @RequestBody AppointmentStatusRequest request
    ) {
        return new AppointmentResponse(
                appointmentId,
                request.patientId(),
                request.providerId(),
                OffsetDateTime.now(),
                request.status(),
                request.note()
        );
    }

    public record PatientPage(
            int page,
            int limit,
            int total,
            List<PatientSummary> patients
    ) {
    }

    public record PatientSummary(
            UUID id,
            String fullName,
            String status,
            String deviceId
    ) {
    }

    public record PatientDetail(
            UUID id,
            String fullName,
            LocalDate dateOfBirth,
            String status,
            String deviceId,
            List<String> conditions,
            Map<String, String> contact
    ) {
    }

    public record CreatePatientRequest(
            String fullName,
            LocalDate dateOfBirth,
            String deviceId,
            List<String> conditions,
            Map<String, String> contact
    ) {
    }

    public record UpdatePatientRequest(
            String fullName,
            LocalDate dateOfBirth,
            String status,
            String deviceId,
            List<String> conditions,
            Map<String, String> contact
    ) {
    }

    public record ScheduleAppointmentRequest(
            UUID patientId,
            String providerId,
            OffsetDateTime startsAt,
            String reason
    ) {
    }

    public record AppointmentStatusRequest(
            UUID patientId,
            String providerId,
            String status,
            String note
    ) {
    }

    public record AppointmentResponse(
            UUID id,
            UUID patientId,
            String providerId,
            OffsetDateTime startsAt,
            String status,
            String reason
    ) {
    }
}
