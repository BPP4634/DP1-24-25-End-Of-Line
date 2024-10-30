import { formValidators } from "../../validators/formValidators";

export const createMatchForm = [
    {
      tag: "Name",
      name: "name",
      type: "text",
      defaultValue: "",
      isRequired: true,
      validators: [formValidators.notEmptyValidator],
    },
    {
      tag: "Number of Players",
      name: "players",
      type: "text",
      defaultValue: "",
      isRequired: true,
      validators: [formValidators.notEmptyValidator],
    },
    {
      tag: "Game Mode",
      name: "gameMode",
      type: "select",
      values: ["Battle Royale", "Cooperativo"],
      defaultValue: "None",
      isRequired: true,
      validators: [formValidators.notEmptyValidator, formValidators.notNoneTypeValidator],
    },
  ];