package com.incidentbuddy.incident_management.services;

import java.util.List;

import com.incidentbuddy.incident_management.payloads.CommentDto;

public interface AssignIncident {
    /**
     * This code snippet is defining an interface named `AssignIncident` that
     * declares several methods
     * related to incident management. Here's a breakdown of what each method does:
     * 
     * @param incidentId
     * @param teamId
     * @param managerId
     */
    public void assignIncidentToTeam(Integer incidentId, Integer teamId, Integer managerId);

    /**
     * The `reassignIncidentToTeam` method in the `AssignIncident` interface is
     * defining a method
     * signature that takes three parameters: `incidentId`, `teamId`, and
     * `managerId`, all of type
     * `Integer`. This method is intended to handle the reassignment of an incident
     * to a different team,
     * where the incident is identified by `incidentId`, the new team is identified
     * by `teamId`, and the
     * manager responsible for the reassignment is identified by `managerId`.
     * 
     * @param incidentId
     * @param teamId
     * @param managerId
     */
    public void reassignIncidentToTeam(Integer incidentId, Integer teamId, Integer managerId);

    /**
     * The `checkCommentsOfIncident` method in the `AssignIncident` interface is
     * declaring a method
     * signature that takes an `incidentId` as an input parameter and returns a list
     * of `CommentDto`
     * objects. This method is intended to retrieve and return the comments
     * associated with a specific
     * incident identified by the provided `incidentId`. The implementation of this
     * method in a class
     * that implements the `AssignIncident` interface would be responsible for
     * fetching and returning
     * the comments related to the specified incident.
     * 
     * @param incidentId
     * @param teamId
     * @param managerId
     */
    public List<CommentDto> checkCommentsOfIncident(Integer incidentId);

    /**
     * The `getIncidentDailySummary` method in the `AssignIncident` interface is
     * declaring a method
     * signature that takes an `incidentId` as an input parameter and returns a
     * `String`. This method
     * is intended to retrieve the daily summary of an incident based on the
     * provided `incidentId`. The
     * implementation of this method in a class that implements the `AssignIncident`
     * interface would be
     * responsible for generating and returning the daily summary information for
     * the specified
     * incident.
     * 
     * @param incidentId
     * @param teamId
     * @param managerId
     */
    public String getIncidentDailySummary(Integer incidentId);

    /**
     * The `getIncidentWeeklySummary` method in the `AssignIncident` interface is
     * declaring a method
     * signature that takes an `incidentId` as an input parameter and returns a
     * `String`. This method is
     * intended to retrieve the weekly summary of an incident based on the provided
     * `incidentId`. The
     * implementation of this method in a class that implements the `AssignIncident`
     * interface would be
     * responsible for generating and returning the weekly summary information for
     * the specified incident.
     * 
     * @param incidentId
     * @param teamId
     * @param managerId
     */
    public String getIncidentWeeklySummary(Integer incidentId);
}
