Feature: Carbon Emission Calculations

  @parallel
  Scenario Outline: Validate carbon emission tracking for facilities
    Given the Greentrend platform is ready
    When a user requests emission calculation for facility "<facilityId>" and activity "<activityType>" with usage <usageAmount> "<unit>"
    Then the API returns a successful response
    And the calculated carbon emission should be calculated properly

    Examples:
      | facilityId | activityType  | usageAmount | unit |
      | FAC-100    | ELECTRICITY   | 150.0       | kWh  |
      | FAC-200    | HEATING       | 300.0       | MJ   |
      | FAC-300    | FUEL          | 50.0        | L    |
      | FAC-400    | WATER_SUPPLY  | 500.0       | L    |
