package com.incidentbuddy.incident_management.services;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.incidentbuddy.incident_management.models.enums.Category;
import com.incidentbuddy.incident_management.models.enums.IncidentStatus;
import com.incidentbuddy.incident_management.models.enums.Priority;
import com.incidentbuddy.incident_management.payloads.IncidentDto;
import com.incidentbuddy.incident_management.payloads.IncidentRequestDto;

public interface IncidentService {

    /**
     * This method `createIncident` in the `IncidentService` interface is used to
     * create a new incident
     * based on the provided `IncidentRequestDto` and the email of the user creating
     * the incident. It
     * takes two parameters: `incidentDto` which is the data for the new incident
     * and `email` which is
     * the email of the user creating the incident.
     * 
     * @param incidentDto
     * @param email
     * @throws JsonMappingException
     * @throws JsonProcessingException
     * @throws IOException
     */
    public void createIncident(IncidentRequestDto incidentDto, String email)
            throws JsonMappingException, JsonProcessingException, IOException;

    /**
     * The `getIncidentById` method in the `IncidentService` interface is used to
     * retrieve an incident
     * based on the provided incident ID. It takes an `incidentId` as a parameter
     * and returns an
     * `IncidentDto` object representing the incident with the corresponding ID.
     * 
     * @param incidentId
     * @return
     */
    public IncidentDto getIncidentById(Integer incidentId);

    /**
     * The `updateIncident` method in the `IncidentService` interface is used to
     * update an existing
     * incident based on the provided incident ID and the new data in the
     * `IncidentRequestDto`. It
     * takes two parameters: `incidentId` which is the ID of the incident to be
     * updated, and
     * incidentDto` which contains the updated data for the incident. This method is
     * responsible for
     * applying the changes specified in the `incidentDto` to the incident
     * identified by `incidentId`.
     * 
     * @param incidentId
     * @param incidentDto
     */
    public void updateIncident(Integer incidentId, IncidentRequestDto incidentDto);

    /**
     * The `deleteIncident` method in the `IncidentService` interface is used to
     * delete an incident
     * based on the provided incident ID. It takes an `incidentId` as a parameter,
     * which identifies the
     * incident to be deleted. This method is responsible for removing the incident
     * from the system
     * based on the given ID.
     * 
     * @param incidentId
     */
    public void deleteIncident(Integer incidentId);

    /**
     * The `getAllIncidents` method in the `IncidentService` interface is used to
     * retrieve a list of
     * all incidents stored in the system. It does not take any parameters and
     * simply returns a list of
     * `IncidentDto` objects, each representing an incident in the system. This
     * method provides a way
     * to fetch all incidents at once for various purposes such as reporting,
     * analysis, or display in
     * the user interface.
     * 
     * @return
     */
    public List<IncidentDto> getAllIncidents();

    /**
     * This method `getIncidentsByStatus` in the `IncidentService` interface is used
     * to retrieve a list
     * of incidents based on the provided `IncidentStatus`. It takes an
     * `IncidentStatus` parameter as
     * `status` and returns a list of `IncidentDto` objects. The method is
     * responsible for fetching all
     * incidents that match the specified status, allowing users to filter and view
     * incidents based on
     * their status.
     * 
     * @param status
     * @return
     */
    public List<IncidentDto> getIncidentsByStatus(IncidentStatus status);

    /**
     * The `getIncidentsByAssignee` method in the `IncidentService` interface is
     * used to retrieve a
     * list of incidents based on the provided `assigneeId`. It takes an
     * `assigneeId` as a parameter
     * and returns a list of `IncidentDto` objects. This method is responsible for
     * fetching all
     * incidents that are assigned to a specific user identified by the
     * `assigneeId`, allowing users to
     * view incidents assigned to them or to a particular assignee.
     * 
     * @param assigneeId
     * @return
     */
    public List<IncidentDto> getIncidentsByAssignee(Integer assigneeId);

    /**
     * The `getIncidentsByReporter` method in the `IncidentService` interface is
     * used to retrieve a list
     * of incidents based on the provided `reporterId`. It takes a `reporterId` as a
     * parameter and
     * returns a list of `IncidentDto` objects. This method is responsible for
     * fetching all incidents
     * that were reported by a specific user identified by the `reporterId`,
     * allowing users to view
     * incidents reported by a particular reporter.
     * 
     * @param reporterId
     * @return
     */
    public List<IncidentDto> getIncidentsByReporter(Integer reporterId);

    /**
     * The `getIncidentsByPriority` method in the `IncidentService` interface is
     * used to retrieve a
     * list of incidents based on the provided `Priority`. It takes a `Priority`
     * parameter as
     * `priority` and returns a list of `IncidentDto` objects. This method is
     * responsible for fetching
     * all incidents that have the specified priority, allowing users to filter and
     * view incidents
     * based on their priority level.
     * 
     * @param priority
     * @return
     */
    public List<IncidentDto> getIncidentsByPriority(Priority priority);

    /**
     * This method `getIncidentsByCategory` in the `IncidentService` interface is
     * used to retrieve a
     * list of incidents based on the provided `Category`. It takes a `Category`
     * parameter as
     * `category` and returns a list of `IncidentDto` objects. This method is
     * responsible for fetching
     * all incidents that belong to the specified category, allowing users to filter
     * and view incidents
     * based on their category.
     * 
     * @param category
     * @return
     */
    public List<IncidentDto> getIncidentsByCategory(Category category);

    /**
     * The `getIncidentsByTeam` method in the `IncidentService` interface is used to
     * retrieve a list of
     * incidents based on the provided `teamId`. It takes a `teamId` as a parameter
     * and returns a list
     * of `IncidentDto` objects. This method is responsible for fetching all
     * incidents that are
     * associated with a specific team identified by the `teamId`. It allows users
     * to view incidents
     * that are related to a particular team within the incident management system.
     * 
     * @param teamId
     * @return
     */
    public List<IncidentDto> getIncidentsByTeam(Integer teamId);

    /**
     * The `getIncidentsByDateRange` method in the `IncidentService` interface is
     * used to retrieve a
     * list of incidents that fall within a specified date range. It takes two
     * parameters: `startDate`
     * and `endDate`, both of type `Date`, representing the start and end dates of
     * the range. The method
     * then returns a list of `IncidentDto` objects that occurred within the
     * specified date range. This
     * functionality allows users to filter and view incidents based on when they
     * occurred.
     * 
     * @param startDate
     * @param endDate
     * @return
     */
    public List<IncidentDto> getIncidentsByDateRange(Date startDate, Date endDate);

    /**
     * The `getIncidentsByKeyword` method in the `IncidentService` interface is used
     * to retrieve a list
     * of incidents that match a specific keyword. It takes a `keyword` parameter as
     * input and returns a
     * list of `IncidentDto` objects. This method is responsible for fetching
     * incidents where the
     * keyword provided is found, allowing users to search for incidents based on a
     * specific keyword or
     * term.
     * 
     * @param keyword
     * @return
     */
    public List<IncidentDto> getIncidentsByKeyword(String keyword);

    /**
     * The `addIncidentComment` method in the `IncidentService` interface is used to
     * add a comment to a
     * specific incident identified by the `incidentId`. It takes three parameters:
     * `incidentId` which
     * is the ID of the incident to which the comment will be added, `comment` which
     * is the text of the
     * comment to be added, and `email` which is the email of the user adding the
     * comment. This method
     * allows users to provide additional information or updates related to a
     * particular incident by
     * adding comments to it.
     * 
     * @param incidentId
     * @param comment
     * @param email
     */
    public void addIncidentComment(Integer incidentId, String comment, String email);

}
