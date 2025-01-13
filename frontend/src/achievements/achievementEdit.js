import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import { Form, Input, Label } from "reactstrap";
import getErrorModal from "./../util/getErrorModal";
import getIdFromUrl from "./../util/getIdFromUrl";
import { useNavigate } from "react-router-dom";
import { createAchievement, editAchievement, getAchievementInfo } from "../util/auxiliaryAPICalls";
export default function AchievementEdit() {
  const id = getIdFromUrl(2);
  const isCreating = id === "new";
  const emptyAchievement = {
    id: null,
    name: "",
    description: "",
    badgeImage: "",
    threshold: 1,
    metric: "GAMES_PLAYED",
    actualDescription: ""
  };
  const [message, setMessage] = useState(null);
  const [isErrorVisible, setIsErrorVisible] = useState(false);
  const [achievement, setAchievement] = useState(emptyAchievement);
  const navigate = useNavigate()

  useEffect(() => {
    if (!isCreating) {
      getAchievementInfo(id)
      .then((a) => setAchievement(a))
      .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) })
    }
  }, [])
  const errorModal = getErrorModal(setIsErrorVisible, isErrorVisible, message);

  function handleSubmit(event) {
    event.preventDefault();
    const action = !isCreating ? editAchievement(achievement.id, achievement) : createAchievement(achievement)
    action
    .then(() => navigate('/achievements'))
    .catch((errMsg) => { setMessage(errMsg); setIsErrorVisible(true) });
  }

  function handleChange(event) {
    const target = event.target;
    const value = target.value;
    const name = target.name;
    setAchievement({ ...achievement, [name]: value });
  }

  return (
    <div className="auth-page-container">
      <h2 className="text-center">
        {!isCreating ? "Edit Achievement" : "Add Achievement"}
      </h2>
      <div className="auth-form-container">
        {errorModal}
        <Form onSubmit={handleSubmit}>
          <div className="custom-form-input">
            <Label for="name" className="custom-form-input-label">
              Name
            </Label>
            <Input
              type="text"
              required
              name="name"
              id="name"
              value={achievement.name || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>
          <div className="custom-form-input">
            <Label for="description" className="custom-form-input-label-not-compulsory">
              Personalized description (optional)
            </Label>
            <Input
              type="text"
              name="description"
              id="description"
              value={achievement.description!=null?achievement.description:achievement.actualDescription || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>
          <div className="custom-form-input">
            <Label for="badgeImage" className="custom-form-input-label-not-compulsory">
              Badge Image Url (optional)
            </Label>
            <Input
              type="text"
              name="badgeImage"
              id="badgeImage"
              value={achievement.badgeImage || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>
          <div className="custom-form-input">
            <Label for="metric" className="custom-form-input-label">
              Metric
            </Label>
            <Input
              type="select"
              required
              name="metric"
              id="metric"
              value={achievement.metric || ""}
              onChange={handleChange}
              className="custom-input"
            >
              <option value="GAMES_PLAYED">GAMES_PLAYED</option>
              <option value="VICTORIES">VICTORIES</option>
              <option value="TOTAL_PLAY_TIME">TOTAL_PLAY_TIME</option>
              <option value="SPECTATOR">SPECTATOR</option>
              <option value="IN_GAME">IN_GAME</option>
              <option value="ENERGY_USED">ENERGY_USED</option>
              <option value="CARDS_PLACED">CARDS_PLACED</option>
            </Input>
          </div>
          <div className="custom-form-input">
            <Label for="theshold" className="custom-form-input-label">
              Threshold value
            </Label>
            <Input
              type="number"
              required
              name="threshold"
              id="threshold"
              value={achievement.threshold || ""}
              onChange={handleChange}
              className="custom-input"
            />
          </div>
          <div className="custom-button-row">
            <button className="auth-button">Save</button>
            <Link
              to={`/achievements`}
              className="auth-button"
              style={{ textDecoration: "none" }}
            >
              Cancel
            </Link>
          </div>
        </Form>
      </div>
    </div>
  );
}