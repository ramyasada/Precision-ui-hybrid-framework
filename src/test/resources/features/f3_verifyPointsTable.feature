
Feature: Verify IPL Points Table

  Scenario: Verify rank 1 team details in points table

    Given user navigates to IPL website for points table verification

    When user opens the Points Table page

    Then user verifies the rank 1 team name matches played and points
